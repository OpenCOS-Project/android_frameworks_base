package android.util;

@android.annotation.Hide
public interface ILauncherIconsExt {
    default android.graphics.drawable.Drawable getCorpIconBadgeColor(android.content.res.Resources arg0) {
        return null;
    }
    default android.graphics.drawable.Drawable getCorpIconBadgeShadow(android.content.res.Resources arg0) {
        return null;
    }
}
