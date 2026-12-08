# NSG 4.8.17 — build51 candidate

Retains the build51 safety hardening and build50 appearance. Exact supported identities: 4.8.14/4081430, 4.8.15/4081530, 4.8.17/4081730. Unknown builds skip version-dependent hooks.

The new profile maps compatibility identifiers without replacing the ClassLoader. It accounts for renamed preference binding/click methods, merged layout/animation wrapper types, byte layout constructors and inherited metric view creation. Each hook feature retains its existing preflight/transaction isolation.

Offline contract checks use independently extracted DEX member signatures from private, user-supplied APKs. Host code/resources are not included in this repository. These checks prove neither UI equivalence nor execution on a phone.

All new-version rendering, LTE/SA/NSA/NR-DC, input, animation, Replay, Testing, folded/unfolded layout and module coexistence outcomes are **PENDING_DEVICE_TEST**. No global display/animation settings are required or changed.

For future hosts: verify exact identity and signer, compare member types AND callers, update this explicit map, run rejected-version and legacy checks, build strictly with dependency verification, and only then perform device acceptance.
