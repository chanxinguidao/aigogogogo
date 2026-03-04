package ILil.ILil.p015lIlii;

import ILil.p020IiL.p025iILLL1.ILL.I1I;
import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* compiled from: AppCompatProgressBarHelper.java */
/* renamed from: ILil.ILil.lI丨lii.丨il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0113il {

    /* renamed from: I1I, reason: collision with root package name */
    public static final int[] f2946I1I = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final ProgressBar f2947IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public Bitmap f2948ILil;

    public C0113il(ProgressBar progressBar) {
        this.f2947IL1Iii = progressBar;
    }

    public void I1I(AttributeSet attributeSet, int i) {
        llI lliI11li1 = llI.I11li1(this.f2947IL1Iii.getContext(), attributeSet, f2946I1I, i, 0);
        Drawable drawableM1013IiL = lliI11li1.m1013IiL(0);
        if (drawableM1013IiL != null) {
            this.f2947IL1Iii.setIndeterminateDrawable(Ilil(drawableM1013IiL));
        }
        Drawable drawableM1013IiL2 = lliI11li1.m1013IiL(1);
        if (drawableM1013IiL2 != null) {
            this.f2947IL1Iii.setProgressDrawable(m1032IL(drawableM1013IiL2, false));
        }
        lliI11li1.m1022lL();
    }

    public final Shape IL1Iii() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    public Bitmap ILil() {
        return this.f2948ILil;
    }

    public final Drawable Ilil(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i = 0; i < numberOfFrames; i++) {
            Drawable drawableM1032IL = m1032IL(animationDrawable.getFrame(i), true);
            drawableM1032IL.setLevel(10000);
            animationDrawable2.addFrame(drawableM1032IL, animationDrawable.getDuration(i));
        }
        animationDrawable2.setLevel(10000);
        return animationDrawable2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: I丨L, reason: contains not printable characters */
    public final Drawable m1032IL(Drawable drawable, boolean z) {
        if (drawable instanceof I1I) {
            I1I i1i = (I1I) drawable;
            Drawable drawableILil = i1i.ILil();
            if (drawableILil != null) {
                i1i.IL1Iii(m1032IL(drawableILil, z));
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i = 0; i < numberOfLayers; i++) {
                    int id = layerDrawable.getId(i);
                    drawableArr[i] = m1032IL(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i2 = 0; i2 < numberOfLayers; i2++) {
                    layerDrawable2.setId(i2, layerDrawable.getId(i2));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.f2948ILil == null) {
                    this.f2948ILil = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(IL1Iii());
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }
}
