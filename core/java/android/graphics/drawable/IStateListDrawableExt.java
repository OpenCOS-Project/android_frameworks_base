package android.graphics.drawable;

@android.annotation.Hide
public interface IStateListDrawableExt {
    default android.graphics.drawable.Drawable hookInflateChildElements(android.graphics.drawable.Drawable arg0, android.content.res.IResourcesImplExt arg1, org.xmlpull.v1.XmlPullParser arg2, android.util.AttributeSet arg3, android.content.res.Resources.Theme arg4, android.content.res.Resources arg5, android.content.res.TypedArray arg6) {
        return null;
    }
}
