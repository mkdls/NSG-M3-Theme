package android.content.pm;
public class PackageManager {
 public static boolean denyNameLookup=true;
 public static class NameNotFoundException extends Exception {}
 public android.content.res.Resources getResourcesForApplication(String n)throws NameNotFoundException {if(denyNameLookup)throw new NameNotFoundException();return new android.content.res.Resources();}
 public android.content.res.Resources getResourcesForApplication(ApplicationInfo info)throws NameNotFoundException {if(!"com.nsgm3".equals(info.packageName))throw new NameNotFoundException();return new android.content.res.Resources();}
}
