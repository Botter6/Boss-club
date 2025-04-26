//package cn.botter.subject.infra.config;
//
//import cn.botter.subject.common.utils.LoginUtil;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.commons.lang3.StringUtils;
//import org.apache.ibatis.executor.Executor;
//import org.apache.ibatis.mapping.MappedStatement;
//import org.apache.ibatis.mapping.SqlCommandType;
//import org.apache.ibatis.plugin.*;
//import org.springframework.stereotype.Component;
//
//import java.lang.reflect.Field;
//import java.util.*;
//
///**
// * @BelongsProject: bo-club
// * @BelongsPackage: cn.botter.subject.infra.config
// * @Author: 爱写Bug的Botter
// * @CreateTime: 2025-04-21:21:52
// * @Description: 拦截mybatisSQL拦截（当sql更新和插入的时候会被拦截到这里）
// * @Version: 1.0
// */
//@Component
//@Slf4j
//@Intercepts({
//        @Signature(type = Executor.class, method = "update", args = {
//                MappedStatement.class, Object.class
//        }),
////        @Signature(type = Executor.class, method = "insert", args = {
////                MappedStatement.class, Object.class
////        }),
//})
//public class MybatisInterceptor implements Interceptor {
//
//    @Override
//    public Object intercept(Invocation invocation) throws Throwable {
//        MappedStatement mappedStatement = (MappedStatement) invocation.getArgs()[0];
//        SqlCommandType sqlCommandType = mappedStatement.getSqlCommandType();
//        Object parameter = invocation.getArgs()[1];
//        if (parameter == null) {
//            return invocation.proceed();
//        }
//        //获取当前用户id
//        String loginId = LoginUtil.getLoginId("loginId");
//        log.info("loginId:{}", loginId);
//        if (StringUtils.isBlank(loginId)) {
//            return invocation.proceed();
//        }
//        replaceEntityProperty(parameter, loginId, sqlCommandType);
//        return invocation.proceed();
//    }
//
//    private void replaceEntityProperty(Object parameter, String loginId, SqlCommandType sqlCommandType) {
//        if (parameter instanceof Map){
//            replaceMap((Map) parameter, loginId, sqlCommandType);
//            return;
//        }
//        replace(parameter, loginId, sqlCommandType);
//    }
//    private void replaceMap(Map parameter, String loginId, SqlCommandType sqlCommandType) {
//        for (Object key : parameter.values()) {
//            replace(key, loginId, sqlCommandType);
//        }
//    }
//    private void replace(Object parameter, String loginId, SqlCommandType sqlCommandType) {
//        if (sqlCommandType == SqlCommandType.INSERT) {
//            dealInsert(parameter , loginId);
//        }else if (sqlCommandType == SqlCommandType.UPDATE) {
//            dealUpdate(parameter , loginId);
//        }
//    }
//
//    private void dealUpdate(Object parameter, String loginId) {
//        Field[] fields = getAllField(parameter);
//        for (Field field : fields) {
//            try {
//                //设置为可访问
//                field.setAccessible(true);
//                Object o = field.get(parameter);
//                if (Objects.nonNull(o)) {
//                    field.setAccessible(false);
//                    continue;
//                }
//                if ("isDeleted".equals(field.getName())) {
//                    field.set(parameter, 0);
//                    field.setAccessible(false);
//                } else if ("updatedBy".equals(field.getName())) {
//                    field.set(parameter, loginId);
//                    field.setAccessible(false);
//                } else if ("updatedTime".equals(field.getName())) {
//                    field.set(parameter, new Date());
//                    field.setAccessible(false);
//                } else {
//                    field.setAccessible(false);
//                }
//            } catch (Exception e) {
//                log.error("dealUpdate.error:{}", e.getMessage(), e);
//            }
//        }
//    }
//
//    private void dealInsert(Object parameter, String loginId) {
//        Field[] fields = getAllField(parameter);
//        for (Field field : fields) {
//            try {
//                field.setAccessible(true);
//                Object o = field.get(parameter);
//                if (Objects.nonNull(o)) {
//                    field.setAccessible(false);
//                    continue;
//                }
//                if ("isDeleted".equals(field.getName())) {
//                    field.set(parameter, 0);
//                    field.setAccessible(false);
//                } else if ("createBy".equals(field.getName())) {
//                    field.set(parameter, loginId);
//                    field.setAccessible(false);
//                } else if ("createTime".equals(field.getName())) {
//                    field.set(parameter, new Date());
//                    field.setAccessible(false);
//                } else {
//                    field.setAccessible(false);
//                }
//            } catch (Exception e) {
//                log.error("dealInsert.error:{}", e.getMessage(), e);
//            }
//        }
//    }
//    private Field[] getAllField(Object object){
//        Class<?> clazz = object.getClass();
//        List<Field> fieldList = new ArrayList<>();
//        while (clazz != null) {
//            fieldList.addAll(new ArrayList<>(Arrays.asList(clazz.getDeclaredFields())));
//            //获取clazz类以及父类
//            clazz = clazz.getSuperclass();
//        }
//        Field[] fields = new Field[fieldList.size()];
//        fieldList.toArray(fields);
//        return fields;
//    }
//    @Override
//    public Object plugin(Object target) {
//        return Plugin.wrap(target, this);
//    }
//
//    @Override
//    public void setProperties(Properties properties) {
//    }
//}
