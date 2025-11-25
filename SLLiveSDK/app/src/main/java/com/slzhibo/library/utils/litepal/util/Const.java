package com.slzhibo.library.utils.litepal.util;

public interface Const {

    interface Config {
        String CASES_KEEP = "keep";
        String CASES_LOWER = "lower";
        String CASES_UPPER = "upper";
        String CONFIGURATION_FILE_NAME = "localLitepal.xml";
        String DB_NAME_SUFFIX = ".db";
    }

    interface Model {
        int MANY_TO_MANY = 3;
        int MANY_TO_ONE = 2;
        int ONE_TO_ONE = 1;
    }

    interface TableSchema {
        String COLUMN_NAME = "name";
        String COLUMN_TYPE = "type";
        int GENERIC_TABLE = 2;
        int INTERMEDIATE_JOIN_TABLE = 1;
        int NORMAL_TABLE = 0;
        String TABLE_NAME = "table_schema";
    }

    interface Utils {
        String TABLE_SCHEMA_CLASS_NAME = "com.slzhibo.library.utils.litepal.model.Table_Schema";
    }
}
