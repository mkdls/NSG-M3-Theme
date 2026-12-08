# Offline safety regressions

Run `python3 tests/run-core-tests.py` with `JAVA_HOME` set to JDK 17 or 21. Tests compile into a temporary directory and require no additional Maven dependency. They are outside Android application source sets and are not packaged in the APK.

`CoreSafetyTest` executes real production `HostVersion`, `HookTransaction`, `WeakRegistry` and `WeakIdentityRegistry`: exact version pairs, preflight/registration failure, rollback, inert partial callbacks, stale-owner removal, garbage collection and 10,000 weak entries.

`MotionSafetyTest` compiles real production `MaterialMotion` and `HostContract` against deliberately small, independently authored Android API doubles. It exercises missing/type-mismatched contracts, 260 ms duration and scale 0/0.5, cancel/completion/detach/reattach/destroy cleanup, old native completion isolation, 10,000 bind/cancel cycles, collection of an unreachable View/listener cycle, nested Activity resource requests, and resource/API failures.

These are Java ownership/control-flow tests. They do not simulate Android rendering, LSPosed hook delivery, real input/Autofill, native FragmentManager timing, popup transitions or physical folding. Heap assertions use bounded GC retries and do not measure Android heap growth or frame performance. Device acceptance is separately marked `PENDING_DEVICE_TEST`.

`PopupSafetyTest` compiles production `PopupMotion` against separate minimal doubles. It preserves the 200/140 ms configuration, rejects non-list popups, checks stale cancel ownership and completion cleanup, then checks listener removal for 10,000 popup cancellations (10,006 assertions). This validates callback state logic only, not Android's property animator scheduling or on-screen popup appearance. It is run separately after both clean builds; it is not part of those earlier clean-copy build inputs.
