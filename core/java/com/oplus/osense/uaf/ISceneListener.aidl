package com.oplus.osense.uaf;

import Bundle;

/** @hide */
oneway interface ISceneListener {
    void onSceneStateChange(int scene, in Bundle data);
}
