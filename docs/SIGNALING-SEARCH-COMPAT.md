# Signaling search strip coexistence correction

Private NSG 4.8.18 / 4081830 candidate, based on build55 rc1. No changes to NSG Tweaks or Export.

The verified Tweaks search strip uses an EditText, result count and three small Buttons. The prior compatibility matcher required its original direct parent. Export can move the same strip under an intermediate header, making this test fail. Generic popup Button styling then adds 16dp start/end padding to narrow actions; the adopted 44dp editor also competes with row padding and its outline.

The correction follows the exact existing Tweaks owner tag through a bounded ancestor walk and validates all five widget roles. Only this recognized strip gets wrap-content row measurement, 48dp action/editor boxes, a flexible editor and intrinsic result-count width. The generic popup editor/button pass skips its controls. The shared popup pass then applies its scoped palette styling. No widgets, search text, listeners, watchers, input type, IME flags or host actions are replaced. Aa's native case-sensitive colour remains owned by Tweaks. No new listeners, polling or global hooks are introduced; binding tags have no View or Activity references. Geometry is checked after later reparenting without setting unchanged LayoutParams.

This does not change any parser, payload, export data, authorisation or modem function. Existing released APKs remain unchanged. Device verification and candidate receipt are maintained privately in the active handoff.