package p000;

import android.app.AlertDialog;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class aq9 implements z18, on1 {

    /* JADX INFO: renamed from: i */
    public final Object f1495i;

    /* JADX INFO: renamed from: j */
    public final Object f1496j;

    public aq9(RunnableC0318ij runnableC0318ij, AlertDialog alertDialog) {
        this.f1495i = alertDialog;
        this.f1496j = runnableC0318ij;
    }

    @Override // p000.z18
    /* JADX INFO: renamed from: a */
    public final int mo545a(int i) {
        CharSequence charSequence = (CharSequence) this.f1495i;
        do {
            i = ((C0888xx) this.f1496j).m12336j(i);
            if (i == -1 || i == charSequence.length()) {
                return -1;
            }
        } while (Character.isWhitespace(charSequence.charAt(i)));
        return i;
    }

    @Override // p000.z18
    /* JADX INFO: renamed from: b */
    public final int mo546b(int i) {
        do {
            i = ((C0888xx) this.f1496j).m12338l(i);
            if (i == -1 || i == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f1495i).charAt(i - 1)));
        return i;
    }

    @Override // p000.z18
    /* JADX INFO: renamed from: c */
    public final int mo547c(int i) {
        do {
            i = ((C0888xx) this.f1496j).m12338l(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f1495i).charAt(i)));
        return i;
    }

    @Override // p000.z18
    /* JADX INFO: renamed from: d */
    public final int mo548d(int i) {
        do {
            i = ((C0888xx) this.f1496j).m12336j(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f1495i).charAt(i - 1)));
        return i;
    }

    @Override // p000.on1
    /* JADX INFO: renamed from: j */
    public final Object mo127j(z3a z3aVar) {
        Bundle bundle;
        fu7 fu7Var = (fu7) this.f1495i;
        Bundle bundle2 = (Bundle) this.f1496j;
        if (!z3aVar.m12881i() || (bundle = (Bundle) z3aVar.m12879g()) == null || !bundle.containsKey("google.messenger")) {
            return z3aVar;
        }
        z3a z3aVarM3671b = fu7Var.m3671b(bundle2);
        m0a m0aVar = m0a.f20652j;
        z3a z3aVar2 = new z3a();
        z3aVarM3671b.f42806b.m4351l(new s2a(m0aVar, gm7.f11487j, z3aVar2));
        z3aVarM3671b.m12886n();
        return z3aVar2;
    }

    public /* synthetic */ aq9(Object obj, Object obj2) {
        this.f1495i = obj;
        this.f1496j = obj2;
    }
}
