package com.oplus.osense.uaf;

import android.os.Bundle;

/** @hide */
oneway interface ISceneListener {
    void onSceneStateChange(int scene, in Bundle data);
}
