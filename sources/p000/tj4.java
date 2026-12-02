package p000;

import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tj4 implements d56 {

    /* JADX INFO: renamed from: a */
    public final View f34049a;

    /* JADX INFO: renamed from: b */
    public final dz3 f34050b;

    /* JADX INFO: renamed from: e */
    public sj4 f34053e;

    /* JADX INFO: renamed from: f */
    public yu8 f34054f;

    /* JADX INFO: renamed from: g */
    public zj9 f34055g;

    /* JADX INFO: renamed from: l */
    public Rect f34060l;

    /* JADX INFO: renamed from: m */
    public final nj4 f34061m;

    /* JADX INFO: renamed from: c */
    public y73 f34051c = new ui4((byte) 3);

    /* JADX INFO: renamed from: d */
    public y73 f34052d = new ui4((byte) 4);

    /* JADX INFO: renamed from: h */
    public bw8 f34056h = new bw8(dx8.f6868b, 4, "");

    /* JADX INFO: renamed from: i */
    public zr3 f34057i = zr3.f43805g;

    /* JADX INFO: renamed from: j */
    public final ArrayList f34058j = new ArrayList();

    /* JADX INFO: renamed from: k */
    public final kf4 f34059k = o99.m7840K(hj4.f12911k, new xh2(this, (byte) 22));

    public tj4(View view, C0138dm c0138dm, dz3 dz3Var) {
        this.f34049a = view;
        this.f34050b = dz3Var;
        this.f34061m = new nj4(c0138dm, dz3Var);
    }

    @Override // p000.d56
    /* JADX INFO: renamed from: a */
    public final InputConnection mo2234a(EditorInfo editorInfo) {
        bw8 bw8Var = this.f34056h;
        ds7.m2480V(editorInfo, bw8Var.f3361a.f32825j, bw8Var.f3362b, this.f34057i);
        oj4 oj4Var = pj4.f27372a;
        if (vm2.m11069d()) {
            vm2.m11068a().m11076i(editorInfo);
        }
        rj7 rj7Var = new rj7(this.f34056h, new b0a(this), this.f34057i.f43808c, this.f34053e, this.f34054f, this.f34055g);
        this.f34058j.add(new WeakReference(rj7Var));
        return rj7Var;
    }
}
