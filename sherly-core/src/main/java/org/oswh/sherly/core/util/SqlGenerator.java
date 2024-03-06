package org.oswh.sherly.core.util;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
class Property {
    private String name;
    private String type;
    private boolean isPK;
    private boolean isLogic;
}

@NoArgsConstructor
@AllArgsConstructor
@Getter
class TableInfo {
    private String tableName;
    private List<Property> propertyList;
}

public class SqlGenerator {
    public static TableInfo getTableInfo(String className) {
        try {
            Class<?> clazz = Class.forName(className);
            TableName tableNameAnnotation = clazz.getAnnotation(TableName.class);
            String tableName = tableNameAnnotation != null ? tableNameAnnotation.value() : null;
            List<Property> propertyList = getPropertyList(clazz);
            return new TableInfo(tableName, propertyList);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    private static String getFieldName(Field field) {
        TableField annotation = field.getAnnotation(TableField.class);
        String name = field.getName();
        if (annotation !=null && StrUtil.isNotBlank(annotation.value())) {
            name = annotation.value();
        }
        return name;
    }

    private static List<Property> getPropertyList(Class<?> clazz) {
        List<Property> propertyList = new ArrayList<>();
        while (clazz != null) {
            Field[] fields = clazz.getDeclaredFields();
            for (Field field : fields) {
                boolean isPK = field.isAnnotationPresent(TableId.class);
                boolean isLogic= field.isAnnotationPresent(TableLogic.class);
                String name = getFieldName(field);
                propertyList.add(new Property(name, field.getType().getName(), isPK, isLogic));
            }
            clazz = clazz.getSuperclass(); // 获取父类
        }
        return propertyList;
    }

    public static String generateCreateTableSql(TableInfo tableInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append("CREATE TABLE IF NOT EXISTS ").append(tableInfo.getTableName()).append(" (").append(System.lineSeparator());
        List<Property> propertyList = tableInfo.getPropertyList();
        for (int i = 0; i < propertyList.size(); i++) {
            Property property = propertyList.get(i);
            sb.append("\t").append(StrUtil.toUnderlineCase(property.getName())).append(" ");
            switch (property.getType()) {
                case "java.lang.Integer":
                    if (property.isLogic()) {
                        sb.append("TINYINT(1) NOT NULL DEFAULT 0");
                    } else {
                        sb.append("INT UNSIGNED NOT NULL");
                    }
                    break;
                case "java.lang.Long":
                    sb.append("BIGINT UNSIGNED NOT NULL");
                    break;
                case "java.lang.String":
                    sb.append("VARCHAR(255) NOT NULL DEFAULT \'\'");
                    break;
                case "java.util.Date":
                    sb.append("DATETIME NOT NULL");
                    break;
                default:
                    if (property.getType().endsWith("Enum")) {
                        sb.append("TINYINT UNSIGNED NOT NULL");
                    } else {
                        throw new RuntimeException("Unsupported type: " + property.getType());
                    }
                    break;
            }
            if (property.isPK()) {
                sb.append(" PRIMARY KEY");
            }
            if (i != propertyList.size() - 1) {
                sb.append(",").append(System.lineSeparator());
            }
        }
        sb.append(System.lineSeparator()).append(");").append(System.lineSeparator());
        return sb.toString();
    }


    public static void main(String[] args) {
        TableInfo tableInfo = getTableInfo("org.oswh.sherly.model.MenuDO");
        String sql = generateCreateTableSql(tableInfo);
        System.out.println(sql);
    }
}