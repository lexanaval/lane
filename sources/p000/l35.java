package p000;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l35 implements p35, n85, nu7 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ long f19041i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f19042j;

    public /* synthetic */ l35(long j, fg0 fg0Var) {
        this.f19041i = j;
        this.f19042j = fg0Var;
    }

    @Override // p000.nu7
    public final Object apply(Object obj) {
        fg0 fg0Var = (fg0) this.f19042j;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f19041i));
        String str = fg0Var.f9339a;
        u37 u37Var = fg0Var.f9341c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(v37.m10943a(u37Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(v37.m10943a(u37Var)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: b */
    public final void mo92b(dq3 dq3Var, int i) {
        r35 r35Var = (r35) this.f19042j;
        dq3Var.mo1262V(r35Var.f29894c, i, this.f19041i);
    }

    @Override // p000.n85
    /* JADX INFO: renamed from: k */
    public final Object mo955k(n65 n65Var, o55 o55Var, int i) {
        try {
            return n65Var.m7440s(o55Var, ms3.m7323n(s45.m9583a(o55Var.f24851c, (Bundle) this.f19042j)), 0, this.f19041i);
        } catch (RuntimeException e) {
            C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return AbstractC0021ak.m350s(e);
        }
    }

    public /* synthetic */ l35(long j, Object obj) {
        this.f19042j = obj;
        this.f19041i = j;
    }
}
