package com.android.internal.widget.floatingtoolbar;

@android.annotation.Hide
public interface IFloatingToolbarExt {
    default android.view.MenuItem modifyAiWriterMenu(android.view.MenuItem arg0) {
        return null;
    }
    default boolean rankingToFront(android.view.MenuItem arg0) {
        return false;
    }
}
