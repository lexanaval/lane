package p000;

import android.graphics.ComposeShader;
import android.graphics.Shader;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class aj1 extends d78 {

    /* JADX INFO: renamed from: d */
    public final d78 f878d;

    /* JADX INFO: renamed from: e */
    public final d78 f879e;

    public aj1(d78 d78Var, d78 d78Var2) {
        this.f878d = d78Var;
        this.f879e = d78Var2;
    }

    @Override // p000.d78
    /* JADX INFO: renamed from: c */
    public final Shader mo321c(long j) {
        Shader shaderMo321c = this.f878d.mo321c(j);
        Shader shaderMo321c2 = this.f879e.mo321c(j);
        return Build.VERSION.SDK_INT >= 29 ? AbstractC0688si.m9806e(shaderMo321c, shaderMo321c2, C0823w5.m11358U(5)) : new ComposeShader(shaderMo321c, shaderMo321c2, C0823w5.m11361X(5));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aj1)) {
            return false;
        }
        aj1 aj1Var = (aj1) obj;
        return this.f878d.equals(aj1Var.f878d) && this.f879e.equals(aj1Var.f879e);
    }

    public final int hashCode() {
        return ((this.f879e.hashCode() + (this.f878d.hashCode() * 31)) * 31) + 5;
    }

    public final String toString() {
        String strM6452G = l14.m6452G(5);
        StringBuilder sb = new StringBuilder("CompositeShaderBrush(dstBrush=");
        sb.append(this.f878d);
        sb.append(", srcBrush=");
        sb.append(this.f879e);
        sb.append(", blendMode=");
        return ov6.m8187o(sb, strM6452G, ")");
    }
}
