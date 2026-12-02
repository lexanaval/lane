package com.google.firebase.messaging;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p000.C0863x8;
import p000.ExecutorC0779uz;
import p000.RunnableC0065bo;
import p000.cg5;
import p000.ct7;
import p000.fu7;
import p000.hm7;
import p000.rg1;
import p000.s58;
import p000.vq8;
import p000.wp9;
import p000.z3a;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessagingService extends Service {

    /* JADX INFO: renamed from: o */
    public static final ArrayDeque f4854o = new ArrayDeque(10);

    /* JADX INFO: renamed from: i */
    public final ExecutorService f4855i;

    /* JADX INFO: renamed from: j */
    public wp9 f4856j;

    /* JADX INFO: renamed from: k */
    public final Object f4857k;

    /* JADX INFO: renamed from: l */
    public int f4858l;

    /* JADX INFO: renamed from: m */
    public int f4859m;

    /* JADX INFO: renamed from: n */
    public fu7 f4860n;

    public FirebaseMessagingService() {
        cg5 cg5Var = new cg5("Firebase-Messaging-Intent-Handle");
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), cg5Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f4855i = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f4857k = new Object();
        this.f4859m = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m1969a(Intent intent) {
        if (intent != null) {
            C0863x8.m11975v(intent);
        }
        synchronized (this.f4857k) {
            int i = this.f4859m - 1;
            this.f4859m = i;
            if (i == 0) {
                stopSelfResult(this.f4858l);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00df  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:58:0x0104  */
    /* JADX WARN: Code duplicated, block: B:60:0x010d  */
    /* JADX WARN: Code duplicated, block: B:63:0x011d  */
    /* JADX WARN: Code duplicated, block: B:67:0x013b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0141  */
    /* JADX WARN: Code duplicated, block: B:73:0x0150  */
    /* JADX WARN: Code duplicated, block: B:74:0x0159  */
    /* JADX INFO: renamed from: b */
    public final void m1970b(Intent intent) {
        String stringExtra;
        Bundle extras;
        ExecutorService executorServiceNewSingleThreadExecutor;
        boolean zM7890G;
        String stringExtra2;
        int i;
        String action = intent.getAction();
        if (!"com.google.android.c2dm.intent.RECEIVE".equals(action) && !"com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(action)) {
            if ("com.google.firebase.messaging.NEW_TOKEN".equals(action)) {
                mo1973e(intent.getStringExtra("token"));
                return;
            }
            if ("com.google.firebase.messaging.FCM_REGISTERED".equals(action)) {
                intent.getStringExtra("token");
                return;
            } else {
                if ("com.google.firebase.messaging.FCM_UNREGISTERED".equals(action)) {
                    intent.getStringExtra("token");
                    return;
                }
                Log.d("FirebaseMessaging", "Unknown intent action: " + intent.getAction());
                return;
            }
        }
        String stringExtra3 = intent.getStringExtra("google.message_id");
        if (TextUtils.isEmpty(stringExtra3)) {
            stringExtra = intent.getStringExtra("message_type");
            if (stringExtra == null) {
                stringExtra = "gcm";
            }
            switch (stringExtra) {
                case -2062414158:
                    if (stringExtra.equals("deleted_messages")) {
                    }
                    break;
                case 102161:
                    if (stringExtra.equals("gcm")) {
                    }
                    break;
                case 814694033:
                    if (stringExtra.equals("send_error")) {
                    }
                    break;
                case 814800675:
                    if (stringExtra.equals("send_event")) {
                    }
                    break;
            }
            /*  JADX ERROR: Method code generation error
                java.lang.NullPointerException: Switch insn not found in header
                	at java.base/java.util.Objects.requireNonNull(Objects.java:233)
                	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                */
            /*
                Method dump skipped, instruction units count: 486
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.FirebaseMessagingService.m1970b(android.content.Intent):void");
        }

        @Override // android.app.Service
        public final synchronized IBinder onBind(Intent intent) {
            wp9 wp9Var;
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "Service received bind request");
            }
            wp9Var = this.f4856j;
            if (wp9Var == null) {
                wp9Var = new wp9(new ct7((Object) this, (byte) 9));
                this.f4856j = wp9Var;
            }
            return wp9Var;
        }

        @Override // android.app.Service
        public final void onDestroy() {
            this.f4855i.shutdown();
            super.onDestroy();
        }

        @Override // android.app.Service
        public final int onStartCommand(Intent intent, int i, int i2) {
            synchronized (this.f4857k) {
                this.f4858l = i2;
                this.f4859m++;
            }
            Intent intent2 = (Intent) ((ArrayDeque) s58.m9589L().f31638m).poll();
            if (intent2 == null) {
                m1969a(intent);
                return 2;
            }
            vq8 vq8Var = new vq8();
            this.f4855i.execute(new RunnableC0065bo((Object) this, (Object) intent2, (Object) vq8Var, (byte) 5));
            z3a z3aVar = vq8Var.f37466a;
            if (z3aVar.m12880h()) {
                m1969a(intent);
                return 2;
            }
            z3aVar.m12873a(new ExecutorC0779uz((byte) 1), new rg1(this, intent, (byte) 3));
            return 3;
        }

        /* JADX INFO: renamed from: c */
        public void mo1971c() {
        }

        /* JADX INFO: renamed from: d */
        public void mo1972d(hm7 hm7Var) {
        }

        /* JADX INFO: renamed from: e */
        public void mo1973e(String str) {
        }
    }
