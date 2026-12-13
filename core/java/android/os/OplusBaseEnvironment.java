package android.os;

import java.io.File;

/** @hide */
public class OplusBaseEnvironment {
    public OplusBaseEnvironment() {
    }

    public static File getMyBigballDirectory() {
        return new File("/my_bigball");
    }

    public static File getMyCarrierDirectory() {
        return new File("/my_carrier");
    }

    public static File getMyCompanyDirectory() {
        return new File("/my_company");
    }

    public static File getMyCountryDirectory() {
        return new File("/my_region");
    }

    public static File getMyEngineeringDirectory() {
        return new File("/my_engineering");
    }

    public static File getMyHeytapDirectory() {
        return new File("/my_heytap");
    }

    public static File getMyOperatorDirectory() {
        return new File("/my_carrier");
    }

    public static File getMyPreloadDirectory() {
        return new File("/my_preload");
    }

    public static File getMyProductDirectory() {
        return new File("/my_product");
    }

    public static File getMyRegionDirectory() {
        return new File("/my_region");
    }

    public static File getMyStockDirectory() {
        return new File("/my_stock");
    }

    public static File getOplusCotaDirectory() {
        return new File("/my_cota");
    }

    public static File getOplusCustomDirectory() {
        return new File("/my_custom");
    }

    public static File getOplusEngineerDirectory() {
        return new File("/my_engineering");
    }

    public static File getOplusProductDirectory() {
        return new File("/my_product");
    }

    public static File getOplusVersionDirectory() {
        return new File("/my_version");
    }

    public static File getReserveDirectory() {
        return new File("/mnt/vendor/oplusreserve");
    }

    public static File getResourceDirectory() {
        return new File("/my_product");
    }

    public static boolean isOplusCotaDirectoryEmpty() {
        return true;
    }

    public static boolean isOplusCustomDirectoryEmpty() {
        return true;
    }

    public static boolean isWhiteListMcp() {
        return false;
    }

    public static final boolean NOT_ALLOW_EXT4_ACCESS = true;
}
