package p000;

import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e22 implements qp8, vn8, nu7 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7047i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f7048j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f7049k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f7050l;

    public /* synthetic */ e22(Object obj, Object obj2, fg0 fg0Var, byte b) {
        this.f7047i = b;
        this.f7048j = obj;
        this.f7050l = obj2;
        this.f7049k = fg0Var;
    }

    @Override // p000.vn8
    /* JADX INFO: renamed from: a */
    public final z3a mo2734a(Object obj) {
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f7048j;
        String str = (String) this.f7049k;
        hv4 hv4Var = (hv4) this.f7050l;
        String str2 = (String) obj;
        b0a b0aVarM1960c = FirebaseMessaging.m1960c(firebaseMessaging.f4844b);
        String strM1962d = firebaseMessaging.m1962d();
        String strM3368a = firebaseMessaging.f4851i.m3368a();
        synchronized (b0aVarM1960c) {
            String strM4715b = hv4.m4715b(System.currentTimeMillis(), str2, strM3368a);
            if (strM4715b != null) {
                SharedPreferences.Editor editorEdit = ((SharedPreferences) b0aVarM1960c.f1944i).edit();
                editorEdit.putString(b0a.m790j(strM1962d, str), strM4715b);
                editorEdit.commit();
            }
        }
        if (firebaseMessaging.f4846d.m2326x() || hv4Var == null || !str2.equals((String) hv4Var.f13376b)) {
            iv2 iv2Var = firebaseMessaging.f4843a;
            iv2Var.m5318a();
            String str3 = iv2Var.f15254b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    iv2Var.m5318a();
                    sb.append(str3);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                boolean zM2326x = firebaseMessaging.f4846d.m2326x();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (zM2326x) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new ep3(firebaseMessaging.f4844b, (byte) 1).m3108V(intent);
            }
        }
        return du4.m2562v(str2);
    }

    @Override // p000.nu7
    public final Object apply(Object obj) {
        ArrayList arrayList;
        pu7 pu7Var;
        String str;
        ArrayList arrayList2;
        int i;
        long jInsert;
        byte[] bArrArray;
        lt4 lt4Var;
        byte b = this.f7047i;
        String str2 = "bytes";
        int i2 = 6;
        int i3 = 5;
        int i4 = 4;
        int i5 = 3;
        lt4 lt4Var2 = lt4.f20373l;
        ArrayList arrayList3 = null;
        Object obj2 = this.f7050l;
        Object obj3 = this.f7049k;
        Object obj4 = this.f7048j;
        int i6 = 0;
        switch (b) {
            case 2:
                int i7 = 2;
                pu7 pu7Var2 = (pu7) obj4;
                ArrayList arrayList4 = (ArrayList) obj2;
                fg0 fg0Var = (fg0) obj3;
                Cursor cursor = (Cursor) obj;
                while (cursor.moveToNext()) {
                    long j = cursor.getLong(0);
                    boolean z = cursor.getInt(7) != 0;
                    C0194f5 c0194f5 = new C0194f5();
                    c0194f5.f8823f = new HashMap();
                    String string = cursor.getString(1);
                    if (string == null) {
                        ArrayList arrayList5 = arrayList3;
                        fr2.m3614m("Null transportName");
                        return arrayList5;
                    }
                    c0194f5.f8818a = string;
                    c0194f5.f8821d = Long.valueOf(cursor.getLong(i7));
                    c0194f5.f8822e = Long.valueOf(cursor.getLong(3));
                    if (z) {
                        String string2 = cursor.getString(4);
                        c0194f5.f8820c = new do2(string2 == null ? pu7.f27891n : new ho2(string2), cursor.getBlob(5));
                        pu7Var = pu7Var2;
                        str = str2;
                        arrayList = arrayList3;
                    } else {
                        String string3 = cursor.getString(4);
                        ho2 ho2Var = string3 == null ? pu7.f27891n : new ho2(string3);
                        Cursor cursorQuery = pu7Var2.m8504f().query("event_payloads", new String[]{str2}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            int length = 0;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(0);
                                arrayList6.add(blob);
                                length += blob.length;
                                arrayList3 = arrayList3;
                            }
                            arrayList = arrayList3;
                            byte[] bArr = new byte[length];
                            int i8 = 0;
                            int length2 = 0;
                            while (i8 < arrayList6.size()) {
                                byte[] bArr2 = (byte[]) arrayList6.get(i8);
                                pu7 pu7Var3 = pu7Var2;
                                String str3 = str2;
                                System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                                length2 += bArr2.length;
                                i8++;
                                pu7Var2 = pu7Var3;
                                str2 = str3;
                            }
                            pu7Var = pu7Var2;
                            str = str2;
                            cursorQuery.close();
                            c0194f5.f8820c = new do2(ho2Var, bArr);
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(6)) {
                        c0194f5.f8819b = Integer.valueOf(cursor.getInt(6));
                    }
                    if (!cursor.isNull(8)) {
                        c0194f5.f8824g = Integer.valueOf(cursor.getInt(8));
                    }
                    if (!cursor.isNull(9)) {
                        c0194f5.f8825h = cursor.getString(9);
                    }
                    if (!cursor.isNull(10)) {
                        c0194f5.f8826i = cursor.getBlob(10);
                    }
                    if (!cursor.isNull(11)) {
                        c0194f5.f8827j = cursor.getBlob(11);
                    }
                    if (!cursor.isNull(12)) {
                        byte[] blob2 = cursor.getBlob(12);
                        if (blob2 == null || blob2.length == 0) {
                            arrayList2 = arrayList;
                        } else {
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(blob2);
                            arrayList2 = new ArrayList();
                            while (byteBufferWrap.hasRemaining() && (i = byteBufferWrap.getInt()) <= byteBufferWrap.remaining()) {
                                byte[] bArr3 = new byte[i];
                                byteBufferWrap.get(bArr3);
                                arrayList2.add(bArr3);
                            }
                        }
                        c0194f5.f8828k = arrayList2;
                    }
                    if (!cursor.isNull(13)) {
                        c0194f5.f8829l = cursor.getString(13);
                    }
                    arrayList4.add(new xf0(j, fg0Var, c0194f5.m3304b()));
                    arrayList3 = arrayList;
                    pu7Var2 = pu7Var;
                    str2 = str;
                    i7 = 2;
                }
                return arrayList3;
            case 3:
                pu7 pu7Var4 = (pu7) obj4;
                jf0 jf0Var = (jf0) obj2;
                do2 do2Var = jf0Var.f16141c;
                String str4 = jf0Var.f16139a;
                fg0 fg0Var2 = (fg0) obj3;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long jSimpleQueryForLong = pu7Var4.m8504f().compileStatement("PRAGMA page_size").simpleQueryForLong() * pu7Var4.m8504f().compileStatement("PRAGMA page_count").simpleQueryForLong();
                kf0 kf0Var = pu7Var4.f27895l;
                if (jSimpleQueryForLong >= kf0Var.f17742a) {
                    pu7Var4.m8507l(1L, lt4Var2, str4);
                    return -1L;
                }
                Long lM8501g = pu7.m8501g(sQLiteDatabase, fg0Var2);
                if (lM8501g != null) {
                    jInsert = lM8501g.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", fg0Var2.f9339a);
                    contentValues.put("priority", Integer.valueOf(v37.m10943a(fg0Var2.f9341c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr4 = fg0Var2.f9340b;
                    if (bArr4 != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr4, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i9 = kf0Var.f17746e;
                byte[] bArr5 = do2Var.f6432b;
                boolean z2 = bArr5.length <= i9;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str4);
                contentValues2.put("timestamp_ms", Long.valueOf(jf0Var.f16142d));
                contentValues2.put("uptime_ms", Long.valueOf(jf0Var.f16143e));
                contentValues2.put("payload_encoding", do2Var.f6431a.f13107a);
                contentValues2.put("code", jf0Var.f16140b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z2));
                contentValues2.put("payload", z2 ? bArr5 : new byte[0]);
                contentValues2.put("product_id", jf0Var.f16145g);
                contentValues2.put("pseudonymous_id", jf0Var.f16146h);
                contentValues2.put("experiment_ids_clear_blob", jf0Var.f16147i);
                contentValues2.put("experiment_ids_encrypted_blob", jf0Var.f16148j);
                ArrayList arrayList7 = jf0Var.f16149k;
                if (arrayList7 == null) {
                    bArrArray = new byte[0];
                } else {
                    byte[][] bArr6 = (byte[][]) arrayList7.toArray(new byte[0][]);
                    int length3 = bArr6.length << 2;
                    int length4 = 0;
                    for (byte[] bArr7 : bArr6) {
                        length4 += bArr7.length;
                    }
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length4 + length3);
                    for (byte[] bArr8 : bArr6) {
                        byteBufferAllocate.putInt(bArr8.length);
                        byteBufferAllocate.put(bArr8);
                    }
                    bArrArray = byteBufferAllocate.array();
                }
                contentValues2.put("experiment_ids_encrypted_list_blob", bArrArray);
                contentValues2.put("pseudonymous_id_update_receiver_class_name", jf0Var.f16150l);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z2) {
                    int iCeil = (int) Math.ceil(((double) bArr5.length) / ((double) i9));
                    for (int i10 = 1; i10 <= iCeil; i10++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr5, (i10 - 1) * i9, Math.min(i10 * i9, bArr5.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i10));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(jf0Var.f16144f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            default:
                pu7 pu7Var5 = (pu7) obj4;
                HashMap map = (HashMap) obj3;
                s58 s58Var = (s58) obj2;
                ArrayList arrayList8 = (ArrayList) s58Var.f31637l;
                Cursor cursor2 = (Cursor) obj;
                pu7Var5.getClass();
                while (cursor2.moveToNext()) {
                    String string4 = cursor2.getString(i6);
                    int i11 = cursor2.getInt(1);
                    lt4 lt4Var3 = lt4.f20371j;
                    if (i11 != 0) {
                        if (i11 == 1) {
                            lt4Var3 = lt4.f20372k;
                        } else if (i11 == 2) {
                            lt4Var = lt4Var2;
                        } else if (i11 == i5) {
                            lt4Var3 = lt4.f20374m;
                        } else if (i11 == i4) {
                            lt4Var3 = lt4.f20375n;
                        } else if (i11 == i3) {
                            lt4Var3 = lt4.f20376o;
                        } else if (i11 == i2) {
                            lt4Var3 = lt4.f20377p;
                        } else {
                            tt4.m10391q("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i11));
                        }
                        lt4Var = lt4Var3;
                    } else {
                        lt4Var = lt4Var3;
                    }
                    long j2 = cursor2.getLong(2);
                    if (!map.containsKey(string4)) {
                        map.put(string4, new ArrayList());
                    }
                    ((List) map.get(string4)).add(new mt4(j2, lt4Var));
                    i2 = 6;
                    i3 = 5;
                    i4 = 4;
                    i5 = 3;
                    i6 = 0;
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    int i12 = ot4.f26211c;
                    arrayList8.add(new ot4((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                long jMo213b = pu7Var5.f27893j.mo213b();
                SQLiteDatabase sQLiteDatabaseM8504f = pu7Var5.m8504f();
                sQLiteDatabaseM8504f.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseM8504f.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        cursorRawQuery.moveToNext();
                        bz8 bz8Var = new bz8(cursorRawQuery.getLong(0), jMo213b);
                        cursorRawQuery.close();
                        sQLiteDatabaseM8504f.setTransactionSuccessful();
                        sQLiteDatabaseM8504f.endTransaction();
                        s58Var.f31636k = bz8Var;
                        s58Var.f31638m = new rb3(new kh8(pu7Var5.m8504f().compileStatement("PRAGMA page_size").simpleQueryForLong() * pu7Var5.m8504f().compileStatement("PRAGMA page_count").simpleQueryForLong(), kf0.f17741f.f17742a));
                        s58Var.f31635j = (String) pu7Var5.f27896m.get();
                        return new ma1((bz8) s58Var.f31636k, Collections.unmodifiableList(arrayList8), (rb3) s58Var.f31638m, (String) s58Var.f31635j);
                    } catch (Throwable th2) {
                        cursorRawQuery.close();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    sQLiteDatabaseM8504f.endTransaction();
                    throw th3;
                }
        }
    }

    @Override // p000.qp8
    /* JADX INFO: renamed from: i */
    public final Object mo2735i() {
        byte b = this.f7047i;
        Object obj = this.f7049k;
        Object obj2 = this.f7050l;
        Object obj3 = this.f7048j;
        switch (b) {
            case 0:
                g22 g22Var = (g22) obj3;
                fg0 fg0Var = (fg0) obj;
                jf0 jf0Var = (jf0) obj2;
                pu7 pu7Var = g22Var.f10379d;
                pu7Var.getClass();
                u37 u37Var = fg0Var.f9341c;
                String str = jf0Var.f16139a;
                String str2 = fg0Var.f9339a;
                if (Log.isLoggable("TRuntime.SQLiteEventStore", 3)) {
                    Log.d("TRuntime.SQLiteEventStore", "Storing event with priority=" + u37Var + ", name=" + str + " for destination " + str2);
                }
                ((Long) pu7Var.m8505i(new e22((Object) pu7Var, (Object) jf0Var, fg0Var, (byte) 3))).getClass();
                g22Var.f10376a.m7902T(fg0Var, 1, false);
                return null;
            default:
                sf0 sf0Var = (sf0) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                fg0 fg0Var2 = (fg0) obj;
                pu7 pu7Var2 = (pu7) sf0Var.f32192c;
                pu7Var2.getClass();
                if (arrayList.iterator().hasNext()) {
                    String strConcat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(pu7.m8502t(arrayList));
                    SQLiteDatabase sQLiteDatabaseM8504f = pu7Var2.m8504f();
                    sQLiteDatabaseM8504f.beginTransaction();
                    try {
                        sQLiteDatabaseM8504f.compileStatement(strConcat).execute();
                        Cursor cursorRawQuery = sQLiteDatabaseM8504f.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                        while (cursorRawQuery.moveToNext()) {
                            try {
                                pu7Var2.m8507l(cursorRawQuery.getInt(0), lt4.f20375n, cursorRawQuery.getString(1));
                            } catch (Throwable th) {
                                cursorRawQuery.close();
                                throw th;
                            }
                        }
                        cursorRawQuery.close();
                        sQLiteDatabaseM8504f.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                        sQLiteDatabaseM8504f.setTransactionSuccessful();
                        sQLiteDatabaseM8504f.endTransaction();
                    } catch (Throwable th2) {
                        sQLiteDatabaseM8504f.endTransaction();
                        throw th2;
                    }
                }
                pu7Var2.m8505i(new l35(((ab1) sf0Var.f32196g).mo213b(), fg0Var2));
                return null;
        }
    }

    public /* synthetic */ e22(Object obj, Object obj2, Object obj3, byte b) {
        this.f7047i = b;
        this.f7048j = obj;
        this.f7049k = obj2;
        this.f7050l = obj3;
    }
}
