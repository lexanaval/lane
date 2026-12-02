package p000;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yl5 extends o64 {
    /* JADX INFO: renamed from: S */
    public static Long m12670S(FileTime fileTime) {
        long millis = fileTime.toMillis();
        Long lValueOf = Long.valueOf(millis);
        if (millis != 0) {
            return lValueOf;
        }
        return null;
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: B */
    public final au2 mo3974B(hz5 hz5Var) {
        hz5 hz5VarM6871q;
        hz5Var.getClass();
        Path path = Paths.get(hz5Var.f13544i.m6017r(), new String[0]);
        path.getClass();
        try {
            BasicFileAttributes attributes = Files.readAttributes(path, (Class<BasicFileAttributes>) BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            Path symbolicLink = attributes.isSymbolicLink() ? Files.readSymbolicLink(path) : null;
            boolean zIsRegularFile = attributes.isRegularFile();
            boolean zIsDirectory = attributes.isDirectory();
            if (symbolicLink != null) {
                String str = hz5.f13543j;
                hz5VarM6871q = C0431ll.m6871q(symbolicLink.toString());
            } else {
                hz5VarM6871q = null;
            }
            Long lValueOf = Long.valueOf(attributes.size());
            FileTime fileTimeCreationTime = attributes.creationTime();
            Long lM12670S = fileTimeCreationTime != null ? m12670S(fileTimeCreationTime) : null;
            FileTime fileTimeLastModifiedTime = attributes.lastModifiedTime();
            Long lM12670S2 = fileTimeLastModifiedTime != null ? m12670S(fileTimeLastModifiedTime) : null;
            FileTime fileTimeLastAccessTime = attributes.lastAccessTime();
            return new au2(zIsRegularFile, zIsDirectory, hz5VarM6871q, lValueOf, lM12670S, lM12670S2, fileTimeLastAccessTime != null ? m12670S(fileTimeLastAccessTime) : null);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: f */
    public final void mo3978f(hz5 hz5Var, hz5 hz5Var2) throws IOException {
        hz5Var.getClass();
        hz5Var2.getClass();
        try {
            Path path = Paths.get(hz5Var.f13544i.m6017r(), new String[0]);
            path.getClass();
            Path path2 = Paths.get(hz5Var2.f13544i.m6017r(), new String[0]);
            path2.getClass();
            Files.move(path, path2, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (UnsupportedOperationException unused) {
            bf2.m1141l("atomic move not supported");
        } catch (NoSuchFileException e) {
            throw new FileNotFoundException(e.getMessage());
        }
    }

    @Override // p000.o64
    public final String toString() {
        return "NioSystemFileSystem";
    }
}
