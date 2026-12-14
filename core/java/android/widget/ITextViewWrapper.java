package android.widget;

@android.annotation.Hide
public interface ITextViewWrapper {
    default Editor getEditor() {
        return null;
    }

    default android.text.Layout.Alignment getLayoutAlignment() {
        return android.text.Layout.Alignment.ALIGN_NORMAL;
    }

    default CharSequence getText() {
        return "";
    }

    default void setMultiNode(boolean enabled) {
    }

    default android.graphics.RenderNode setMultiNodeIcon(boolean enabled) {
        return null;
    }

    default android.graphics.RenderNode setMultiNodeText(boolean enabled) {
        return null;
    }

    default void setTextAlpha(float alpha) {
    }

    default ITextViewExt getTextViewExt() {
        return new ITextViewExt() {};
    }
}
