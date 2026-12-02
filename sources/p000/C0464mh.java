package p000;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: mh */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0464mh {

    /* JADX INFO: renamed from: g */
    public static final Uri f22221g = Uri.parse("content://androidx.car.app.connection");

    /* JADX INFO: renamed from: a */
    public final Context f22222a;

    /* JADX INFO: renamed from: b */
    public final o65 f22223b;

    /* JADX INFO: renamed from: c */
    public final ExecutorService f22224c;

    /* JADX INFO: renamed from: d */
    public final C0427lh f22225d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f22226e;

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f22227f;

    public C0464mh(Context context, o65 o65Var) {
        ExecutorService executorServiceNewSingleThreadExecutor;
        this.f22222a = context.getApplicationContext();
        this.f22223b = o65Var;
        synchronized (ni0.class) {
            executorServiceNewSingleThreadExecutor = ni0.f23848i;
            if (executorServiceNewSingleThreadExecutor == null) {
                String str = fh9.f9454a;
                executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC0619qo((byte) 1));
                ni0.f23848i = executorServiceNewSingleThreadExecutor;
            }
        }
        this.f22224c = executorServiceNewSingleThreadExecutor;
        this.f22225d = new C0427lh(this, (byte) 0);
        this.f22226e = new AtomicBoolean();
        this.f22227f = new AtomicBoolean();
        executorServiceNewSingleThreadExecutor.execute(new RunnableC0390kh(this, (byte) 1));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e A[Catch: Exception -> 0x004b, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x004b, blocks: (B:3:0x0009, B:11:0x002e, B:17:0x003b, B:25:0x004a, B:24:0x0047, B:7:0x0021, B:9:0x0028, B:13:0x0032, B:21:0x0042), top: B:35:0x0009, inners: #0, #2 }] */
    /* JADX INFO: renamed from: a */
    public final void m7182a() {
        AtomicBoolean atomicBoolean = this.f22226e;
        boolean z = atomicBoolean.get();
        boolean z2 = false;
        try {
            Cursor cursorQuery = this.f22222a.getContentResolver().query(f22221g, new String[]{"CarConnectionState"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("CarConnectionState");
                    if (columnIndex == -1 || !cursorQuery.moveToNext()) {
                        cursorQuery.close();
                    } else {
                        boolean z3 = cursorQuery.getInt(columnIndex) != 0;
                        cursorQuery.close();
                        z2 = z3;
                    }
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } else if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception unused) {
        }
        atomicBoolean.set(z2);
        if (z == z2 || this.f22227f.get()) {
            return;
        }
        this.f22223b.run();
    }
}
