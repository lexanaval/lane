package p000;

import android.graphics.RenderEffect;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gy0 {

    /* JADX INFO: renamed from: a */
    public RenderEffect f11920a;

    /* JADX INFO: renamed from: b */
    public final float f11921b;

    /* JADX INFO: renamed from: c */
    public final float f11922c;

    /* JADX INFO: renamed from: d */
    public final byte f11923d;

    /* JADX WARN: Multi-variable type inference failed */
    public gy0(float f, float f2, int i) {
        this.f11921b = f;
        this.f11922c = f2;
        this.f11923d = i;
    }

    /* JADX INFO: renamed from: a */
    public final RenderEffect m4322a() {
        RenderEffect renderEffectCreateOffsetEffect = this.f11920a;
        if (renderEffectCreateOffsetEffect == null) {
            float f = this.f11921b;
            float f2 = this.f11922c;
            renderEffectCreateOffsetEffect = (f == 0.0f && f2 == 0.0f) ? RenderEffect.createOffsetEffect(0.0f, 0.0f) : RenderEffect.createBlurEffect(f, f2, ni0.m7557k0(this.f11923d));
            this.f11920a = renderEffectCreateOffsetEffect;
        }
        return renderEffectCreateOffsetEffect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gy0)) {
            return false;
        }
        gy0 gy0Var = (gy0) obj;
        return this.f11921b == gy0Var.f11921b && this.f11922c == gy0Var.f11922c && this.f11923d == gy0Var.f11923d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11923d) + ml1.m7213a(this.f11922c, Float.hashCode(this.f11921b) * 31, 31);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7227o("BlurEffect(renderEffect=null, radiusX=", this.f11921b, ", radiusY=", this.f11922c, ", edgeTreatment="), bz4.m1408v(this.f11923d), ")");
    }
}
