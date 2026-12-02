package p000;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class st4 {

    /* JADX INFO: renamed from: a */
    public static volatile byte f32845a = 0;

    /* JADX INFO: renamed from: b */
    public static final zf5 f32846b = new zf5((byte) 1);

    /* JADX INFO: renamed from: c */
    public static final zf5 f32847c = new zf5((byte) 0);

    /* JADX INFO: renamed from: d */
    public static volatile zf5 f32848d;

    /* JADX INFO: renamed from: e */
    public static final String[] f32849e;

    static {
        String property;
        try {
            property = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            property.equalsIgnoreCase("true");
        }
        f32849e = new String[]{"2.0"};
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m9924a() {
        ArrayList arrayList = new ArrayList();
        final ClassLoader classLoader = st4.class.getClassLoader();
        String property = System.getProperty("slf4j.provider");
        zf5 zf5Var = null;
        if (property != null && !property.isEmpty()) {
            try {
                String str = "Attempting to load provider \"" + property + "\" specified via \"slf4j.provider\" system property";
                if (tc5.m10158a(2) >= tc5.m10158a(mn7.f22515b)) {
                    mn7.m7254b().println("SLF4J(I): ".concat(str));
                }
                zf5Var = (zf5) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (ClassCastException e) {
                mn7.m7253a("Specified SLF4JServiceProvider (" + property + ") does not implement SLF4JServiceProvider interface", e);
            } catch (ClassNotFoundException e2) {
                e = e2;
                mn7.m7253a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (IllegalAccessException e3) {
                e = e3;
                mn7.m7253a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InstantiationException e4) {
                e = e4;
                mn7.m7253a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (NoSuchMethodException e5) {
                e = e5;
                mn7.m7253a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InvocationTargetException e6) {
                e = e6;
                mn7.m7253a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            }
        }
        if (zf5Var != null) {
            arrayList.add(zf5Var);
            return arrayList;
        }
        Iterator it = (System.getSecurityManager() == null ? ServiceLoader.load(zf5.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: rt4
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return ServiceLoader.load(zf5.class, classLoader);
            }
        })).iterator();
        while (it.hasNext()) {
            try {
                arrayList.add((zf5) it.next());
            } catch (ServiceConfigurationError e7) {
                mn7.m7254b().println("SLF4J(E): ".concat("A service provider failed to instantiate:\n" + e7.getMessage()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static qt4 m9925b(String str) {
        zf5 zf5Var;
        vp3 vp3Var;
        vp3 vp3Var2;
        if (f32845a == 0) {
            synchronized (st4.class) {
                if (f32845a == 0) {
                    f32845a = (byte) 1;
                    m9926c();
                }
            }
        }
        byte b = f32845a;
        if (b != 1) {
            vp3Var = null;
            if (b == 2) {
                fr2.m3619r("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
            } else if (b == 3) {
                zf5Var = f32848d;
            } else if (b == 4) {
                zf5Var = f32847c;
            } else {
                fr2.m3619r("Unreachable code");
            }
            return vp3Var.mo5766g(str);
        }
        zf5Var = f32846b;
        switch (zf5Var.f43298a) {
            case 0:
                vp3Var2 = (C0769up) zf5Var.f43299b;
                break;
            default:
                vp3Var2 = (C0358jn) zf5Var.f43299b;
                break;
        }
        vp3Var = vp3Var2;
        return vp3Var.mo5766g(str);
    }

    /* JADX INFO: renamed from: c */
    public static final void m9926c() {
        try {
            ArrayList arrayListM9924a = m9924a();
            m9930g(arrayListM9924a);
            if (arrayListM9924a.isEmpty()) {
                f32845a = (byte) 4;
                mn7.m7255c("No SLF4J providers were found.");
                mn7.m7255c("Defaulting to no-operation (NOP) logger implementation");
                mn7.m7255c("See https://www.slf4j.org/codes.html#noProviders for further details.");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    ClassLoader classLoader = st4.class.getClassLoader();
                    Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
                    while (systemResources.hasMoreElements()) {
                        linkedHashSet.add(systemResources.nextElement());
                    }
                } catch (IOException e) {
                    mn7.m7253a("Error getting resources from path", e);
                }
                m9929f(linkedHashSet);
            } else {
                f32848d = (zf5) arrayListM9924a.get(0);
                f32848d.getClass();
                f32848d.getClass();
                f32845a = (byte) 3;
                m9928e(arrayListM9924a);
            }
            m9927d();
            if (f32845a == 3) {
                try {
                    switch (f32848d.f43298a) {
                        case 0:
                            boolean z = false;
                            for (String str : f32849e) {
                                if ("2.0.99".startsWith(str)) {
                                    z = true;
                                }
                            }
                            if (z) {
                                return;
                            }
                            mn7.m7255c("The requested version 2.0.99 by your slf4j provider is not compatible with " + Arrays.asList(f32849e).toString());
                            mn7.m7255c("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
                            return;
                        default:
                            throw new UnsupportedOperationException();
                    }
                } catch (Throwable th) {
                    mn7.m7253a("Unexpected problem occurred during version sanity check", th);
                }
            }
        } catch (Exception e2) {
            f32845a = (byte) 2;
            mn7.m7253a("Failed to instantiate SLF4J LoggerFactory", e2);
            throw new IllegalStateException("Unexpected initialization failure", e2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m9927d() {
        zf5 zf5Var = f32846b;
        synchronized (zf5Var) {
            ((C0358jn) zf5Var.f43299b).f16459i = true;
            ArrayList arrayList = new ArrayList(((ConcurrentHashMap) ((C0358jn) zf5Var.f43299b).f16460j).values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tn8 tn8Var = (tn8) obj;
                tn8Var.f34427j = m9925b(tn8Var.f34426i);
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) ((C0358jn) f32846b.f43299b).f16461k;
        int size2 = linkedBlockingQueue.size();
        ArrayList arrayList2 = new ArrayList(128);
        int i2 = 0;
        while (linkedBlockingQueue.drainTo(arrayList2, 128) != 0) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                un8 un8Var = (un8) obj2;
                if (un8Var != null) {
                    tn8 tn8Var2 = un8Var.f35933b;
                    String str = tn8Var2.f34426i;
                    if (tn8Var2.f34427j == null) {
                        fr2.m3619r("Delegate logger cannot be null at this state.");
                        return;
                    } else if (!(tn8Var2.f34427j instanceof yf5)) {
                        if (!tn8Var2.m10347k()) {
                            mn7.m7255c(str);
                        } else if (tn8Var2.mo8934i(un8Var.f35932a) && tn8Var2.m10347k()) {
                            try {
                                tn8Var2.f34429l.invoke(tn8Var2.f34427j, un8Var);
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                            }
                        }
                    }
                }
                int i4 = i2 + 1;
                if (i2 == 0) {
                    if (un8Var.f35933b.m10347k()) {
                        mn7.m7255c("A number (" + size2 + ") of logging calls during the initialization phase have been intercepted and are");
                        mn7.m7255c("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        mn7.m7255c("See also https://www.slf4j.org/codes.html#replay");
                    } else if (!(un8Var.f35933b.f34427j instanceof yf5)) {
                        mn7.m7255c("The following set of substitute loggers may have been accessed");
                        mn7.m7255c("during the initialization phase. Logging calls during this");
                        mn7.m7255c("phase were not honored. However, subsequent logging calls to these");
                        mn7.m7255c("loggers will work as normally expected.");
                        mn7.m7255c("See also https://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                i2 = i4;
            }
            arrayList2.clear();
        }
        C0358jn c0358jn = (C0358jn) f32846b.f43299b;
        ((ConcurrentHashMap) c0358jn.f16460j).clear();
        ((LinkedBlockingQueue) c0358jn.f16461k).clear();
    }

    /* JADX INFO: renamed from: e */
    public static void m9928e(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            fr2.m3619r("No providers were found which is impossible after successful initialization.");
            return;
        }
        if (arrayList.size() > 1) {
            String str = "Actual provider is of type [" + arrayList.get(0) + "]";
            if (tc5.m10158a(2) >= tc5.m10158a(mn7.f22515b)) {
                mn7.m7254b().println("SLF4J(I): ".concat(str));
                return;
            }
            return;
        }
        String str2 = "Connected with provider of type [" + ((zf5) arrayList.get(0)).getClass().getName() + "]";
        int i = mn7.f22514a;
        if (tc5.m10158a(1) >= tc5.m10158a(mn7.f22515b)) {
            mn7.m7254b().println("SLF4J(D): ".concat(str2));
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m9929f(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.isEmpty()) {
            return;
        }
        mn7.m7255c("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            mn7.m7255c("Ignoring binding found at [" + ((URL) it.next()) + "]");
        }
        mn7.m7255c("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    /* JADX INFO: renamed from: g */
    public static void m9930g(ArrayList arrayList) {
        if (arrayList.size() > 1) {
            mn7.m7255c("Class path contains multiple SLF4J providers.");
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mn7.m7255c("Found provider [" + ((zf5) obj) + "]");
            }
            mn7.m7255c("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }
}
