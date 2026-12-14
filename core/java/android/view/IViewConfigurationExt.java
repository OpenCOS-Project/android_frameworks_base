package android.view;

@android.annotation.Hide
public interface IViewConfigurationExt {
    default int getFoldMaximumDrawingCacheSize(android.content.Context arg0, android.content.res.Configuration arg1) {
        return 0;
    }
}
