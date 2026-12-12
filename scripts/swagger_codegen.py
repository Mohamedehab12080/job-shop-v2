#!/usr/bin/env python3
"""Config-driven OpenAPI / Swagger code generator driven by scripts/swagger-modules.json."""

import argparse
import json
import os
from pathlib import Path
import shutil
import subprocess
import sys
from typing import Dict, List, Set

ROOT_DIR = Path(__file__).resolve().parent.parent
DEFAULT_CONFIG = Path(__file__).resolve().parent / "swagger-modules.json"


def load_config(config_path: Path) -> Dict:
    with config_path.open("r", encoding="utf-8") as fh:
        return json.load(fh)


def resolve_mvn_executable() -> str:
    if os.name == "nt":
        for candidate in ("mvn.cmd", "mvn.bat", "mvn"):
            found = shutil.which(candidate)
            if found:
                return found
    return shutil.which("mvn") or "mvn"


def collect_cleanup_filenames(config: Dict, target_module: str) -> Set[str]:
    shared = config.get("sharedModels", {})
    to_delete: Set[str] = set(shared.get("alwaysDelete", []))

    for owner, filenames in shared.get("ownedByModule", {}).items():
        if owner != target_module:
            to_delete.update(filenames)

    modules = config.get("modules", {})
    target_delete = (
        modules.get(target_module, {})
        .get("tasks", {})
        .get("model", {})
        .get("delete", {})
    )
    to_delete.update(target_delete.get("ifIsTargetModule", []))

    for mod_name, mod_cfg in modules.items():
        if mod_name != target_module:
            other_delete = mod_cfg.get("tasks", {}).get("model", {}).get("delete", {})
            to_delete.update(other_delete.get("ifNotTargetModule", []))

    return to_delete


def run_mvn(
    mvn_bin: str,
    pom_path: Path,
    profile: str,
    package_prefix: str,
    offline: bool,
    debug: bool,
    dry_run: bool,
) -> None:
    cmd: List[str] = [mvn_bin]
    if offline:
        cmd.append("-o")
    if debug:
        cmd.append("-X")
    cmd.extend(
        [
            "-f",
            str(pom_path),
            "process-sources",
            f"-P{profile}",
            f"-Dswagger.package.path.prefix={package_prefix}",
        ]
    )
    print("+", " ".join(cmd))
    if dry_run:
        return
    subprocess.run(cmd, cwd=str(ROOT_DIR), check=True)


def generate_module(
    config: Dict,
    module_name: str,
    only: str,
    offline: bool,
    debug: bool,
    dry_run: bool,
) -> None:
    modules = config.get("modules", {})
    if module_name not in modules:
        available = ", ".join(sorted(modules.keys()))
        raise SystemExit(f"Unknown module '{module_name}'. Available modules: {available}")

    mod_cfg = modules[module_name]
    mod_root = ROOT_DIR / mod_cfg["pathPrefix"].lstrip("/")
    pkg_prefix = mod_cfg["packagePrefix"]
    pkg_rel = pkg_prefix.replace(".", "/")
    tasks = mod_cfg.get("tasks", {})
    mvn_bin = resolve_mvn_executable()

    if only in ("all", "models") and "model" in tasks:
        model_rel = tasks["model"]["modulePath"].lstrip("/")
        model_pom = mod_root / model_rel / "pom.xml"
        print(f"\n=== [{module_name}] Generating models -> {model_pom} ===")
        run_mvn(mvn_bin, model_pom, "service-swagger-models", pkg_prefix, offline, debug, dry_run)

        gen_dir = mod_root / model_rel / "src" / "main" / "java" / pkg_rel / "model" / "generated"
        cleanup_files = collect_cleanup_filenames(config, module_name)
        for filename in sorted(cleanup_files):
            candidate = gen_dir / filename
            if candidate.exists():
                print(f"  - Removing shared duplicate: {candidate.relative_to(ROOT_DIR)}")
                if not dry_run:
                    candidate.unlink()

    if only in ("all", "core") and "core" in tasks:
        core_rel = tasks["core"]["modulePath"].lstrip("/")
        core_pom = mod_root / core_rel / "pom.xml"
        print(f"\n=== [{module_name}] Generating controllers -> {core_pom} ===")
        run_mvn(mvn_bin, core_pom, "service-swagger-controllers", pkg_prefix, offline, debug, dry_run)


def parse_args(argv: List[str]) -> argparse.Namespace:
    # Accept legacy `-M<module>` syntax smoothly alongside `--module` or positional `<module>`
    normalized: List[str] = []
    for arg in argv:
        if arg.startswith("-M") and len(arg) > 2:
            normalized.extend(["--module", arg[2:]])
        else:
            normalized.append(arg)

    parser = argparse.ArgumentParser(description="Job Shop OpenAPI / Swagger Maven Codegen Runner")
    parser.add_argument("target", nargs="?", help="Module key from swagger-modules.json (e.g. service-user)")
    parser.add_argument("-m", "--module", dest="module_opt", help="Module key from swagger-modules.json")
    parser.add_argument("--all", action="store_true", help="Generate code for every module in swagger-modules.json")
    parser.add_argument("--list", action="store_true", help="List configured modules and exit")
    parser.add_argument("--only", choices=["all", "models", "core"], default="all", help="Select generation stage")
    parser.add_argument("-o", "--offline", action="store_true", help="Pass -o (offline mode) to Maven")
    parser.add_argument("--debug", action="store_true", help="Pass -X debug logging to Maven")
    parser.add_argument("--dry-run", action="store_true", help="Print commands without executing Maven or deleting files")
    parser.add_argument("--config", type=Path, default=DEFAULT_CONFIG, help="Path to swagger-modules.json")
    return parser.parse_args(normalized)


def main() -> int:
    args = parse_args(sys.argv[1:])
    config = load_config(args.config)
    modules = config.get("modules", {})

    if args.list:
        for name, cfg in modules.items():
            stages = "/".join(cfg.get("tasks", {}).keys())
            print(f"{name:22s} {cfg['pathPrefix']:24s} {cfg['packagePrefix']} [{stages}]")
        return 0

    module_name = args.module_opt or args.target
    if args.all:
        targets = list(modules.keys())
    elif module_name:
        targets = [module_name]
    else:
        raise SystemExit("Provide a module key (e.g. service-user), --all, or --list.")

    for target in targets:
        generate_module(
            config=config,
            module_name=target,
            only=args.only,
            offline=args.offline,
            debug=args.debug,
            dry_run=args.dry_run,
        )

    print("\nSwagger generation completed successfully.")
    return 0


if __name__ == "__main__":
    sys.exit(main())
