package android.graphics;

@android.annotation.Hide
public interface IComposeShaderWrapper {
    default android.graphics.Shader getShaderA() {
        return null;
    }
    default android.graphics.Shader getShaderB() {
        return null;
    }
}
