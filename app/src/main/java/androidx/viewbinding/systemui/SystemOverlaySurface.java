package androidx.viewbinding.systemui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.PixelFormat;
import android.opengl.GLSurfaceView;
import android.opengl.GLSurfaceView.Renderer;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.inputmethod.InputMethodManager;

import com.unity3d.player.UnityPlayer;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class SystemOverlaySurface extends GLSurfaceView implements Renderer {
    public static UnityPlayer gameSurface;
    public static SystemOverlaySurface instance;
    public Activity actInit;

    static {
        System.loadLibrary("_ozMod");
    }

    public SystemOverlaySurface(Context context) {
        super(context);
        setEGLConfigChooser(8, 8, 8, 8, 16, 0);
        getHolder().setFormat(PixelFormat.TRANSLUCENT);
        setEGLContextClientVersion(3);
        setRenderer(this);
    }

    public static void ShowKeyboard() {
        final SystemOverlaySurface surface = instance;
        if (surface == null) {
            return;
        }

        final Activity activity = surface.actInit;
        if (activity == null) {
            return;
        }

        activity.runOnUiThread(() -> {
            if (instance != surface || activity.isFinishing() || activity.isDestroyed()) {
                return;
            }

            IBinder windowToken = surface.getWindowToken();
            if (windowToken == null) {
                return;
            }

            InputMethodManager keyboard = (InputMethodManager)
                    activity.getSystemService(Context.INPUT_METHOD_SERVICE);

            if (keyboard != null) {
                keyboard.toggleSoftInputFromWindow(
                        windowToken,
                        InputMethodManager.SHOW_FORCED,
                        0
                );
            }
        });
    }

    public static native boolean HandleInput(int i, float f, float f2, int i2);

    @Override
    public native void onDrawFrame(GL10 gl10);

    @Override
    public native void onPause();

    @Override
    public native void onResume();

    @Override
    public native void onSurfaceChanged(GL10 gl10, int i, int i2);

    @Override
    public native void onSurfaceCreated(GL10 gl10, EGLConfig eglConfig);

    @Override
    public native boolean dispatchKeyEvent(KeyEvent e);

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public native boolean onTouchEvent(MotionEvent e);

    public static byte getSym(int arg1, int arg2) {
        return (byte) (arg1 >> arg2);
    }

    public static native void Start(Activity context, UnityPlayer player);
}
