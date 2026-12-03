from ml.preprocessing import cleanup, extract_skill_tokens, normalize_text


def test_preserves_tech_symbols_and_frameworks():
    normalized = normalize_text("C#, .NET Core, ASP.NET, C++, Node.js, React.js")
    assert "csharp" in normalized
    assert "dotnetcore" in normalized
    assert "aspdotnet" in normalized
    assert "cpp" in normalized
    assert "nodejs" in normalized
    assert "reactjs" in normalized


def test_expands_common_it_abbreviations():
    normalized = normalize_text("JS, TS, K8s, ML, Postgres")
    assert "javascript" in normalized
    assert "typescript" in normalized
    assert "kubernetes" in normalized
    assert "machine learning" in normalized
    assert "postgresql" in normalized


def test_extract_skill_tokens_deduplicates_and_cleans():
    tokens = extract_skill_tokens(["Java", "SpringBoot", "java", "  ", "MySQL"])
    assert tokens == ["java", "spring boot", "mysql"]
    assert cleanup(["HTML5, CSS3"]) == ["html css"]
