"""Job Shop ML recommendation engine package."""

import os

# Keep OpenBLAS/OMP single-threaded per process to avoid Windows/container virtual commit spikes.
os.environ.setdefault("OPENBLAS_NUM_THREADS", "1")
os.environ.setdefault("OMP_NUM_THREADS", "1")
os.environ.setdefault("MKL_NUM_THREADS", "1")

