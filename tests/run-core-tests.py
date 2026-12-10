"""Compile and run dependency-free safety regressions with JDK 17+."""
import os, pathlib, subprocess, tempfile
root = pathlib.Path(__file__).resolve().parents[1]
java_home = os.environ.get("JAVA_HOME")
def java_tool(name):
    return str(pathlib.Path(java_home) / "bin" / name) if java_home else name
with tempfile.TemporaryDirectory(prefix="nsg-theme-tests-") as output:
    sources = [root / "app/src/main/java/com/nsgm3" / (name + ".java")
               for name in ["HookTransaction", "HostVersion", "HostProfile", "WeakRegistry", "WeakIdentityRegistry"]]
    subprocess.run([java_tool("javac"), "-encoding", "UTF-8", "-d", output,
                    *map(str, sources), str(root / "tests/CoreSafetyTest.java"), str(root / "tests/HostProfileTest.java")], check=True)
    subprocess.run([java_tool("java"), "-cp", output, "com.nsgm3.CoreSafetyTest"], check=True)
    subprocess.run([java_tool("java"), "-cp", output, "com.nsgm3.HostProfileTest"], check=True)

with tempfile.TemporaryDirectory(prefix="nsg-motion-tests-") as output:
    sources = list((root / "tests/motion-stubs").rglob("*.java"))
    sources += [root / "app/src/main/java/com/nsgm3" / (name + ".java")
                for name in ["MaterialMotion", "WeakIdentityRegistry", "HostContract", "HostProfile", "HostVersion"]]
    sources += [root / "tests/MotionSafetyTest.java"]
    subprocess.run([java_tool("javac"), "-encoding", "UTF-8", "-d", output, *map(str, sources)], check=True)
    subprocess.run([java_tool("java"), "-cp", output, "com.nsgm3.MotionSafetyTest"], check=True)

with tempfile.TemporaryDirectory(prefix="nsg-popup-tests-") as output:
    sources = list((root / "tests/popup-stubs").rglob("*.java"))
    sources += [root / "app/src/main/java/com/nsgm3/PopupMotion.java", root / "tests/PopupSafetyTest.java"]
    subprocess.run([java_tool("javac"), "-encoding", "UTF-8", "-d", output, *map(str, sources)], check=True)
    subprocess.run([java_tool("java"), "-cp", output, "com.nsgm3.PopupSafetyTest"], check=True)

with tempfile.TemporaryDirectory(prefix="nsg-palette-tests-") as output:
    sources = list((root / "tests/palette-stubs").rglob("*.java"))
    sources += [root / "app/src/main/java/com/nsgm3" / (name + ".java") for name in ["PaletteSpec", "ThemePalette", "GradientColorFactory"]]
    sources += [root / "tests/PaletteSpecTest.java", root / "tests/ThemePaletteLifecycleTest.java"]
    subprocess.run([java_tool("javac"), "-encoding", "UTF-8", "-d", output, *map(str, sources)], check=True)
    subprocess.run([java_tool("java"), "-cp", output, "com.nsgm3.PaletteSpecTest"], check=True)
    for mode in ["DEFAULT", "GREEN", "SYSTEM_DYNAMIC", "API29", "MISSING"]:
        subprocess.run([java_tool("java"), "-cp", output, "com.nsgm3.ThemePaletteLifecycleTest", mode], check=True)
