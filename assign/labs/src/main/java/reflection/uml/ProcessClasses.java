package reflection.uml;

import java.util.*;
import reflection.uml.ReflectionData.*;
import java.lang.reflect.*;

public class ProcessClasses {

    List<Link> getSuperclasses(Class<?> c, List<Class<?>> javaClasses) {
        List<Link> superclasses = new ArrayList<>();
        Class<?> superclass = c.getSuperclass();
        if (superclass != null && javaClasses.contains(superclass)) {
            superclasses.add(new Link(c.getSimpleName(), superclass.getSimpleName(), LinkType.SUPERCLASS));
        }

        for (Class<?> iface : c.getInterfaces()) {
            if (javaClasses.contains(iface)) {
                superclasses.add(new Link(c.getSimpleName(), iface.getSimpleName(), LinkType.SUPERCLASS));
            }
        }
        return superclasses;
    }

    ClassType getClassType(Class<?> c) {
        if (c.isInterface()) {
            return ClassType.INTERFACE;
        } else if (Modifier.isAbstract(c.getModifiers())) {
            return ClassType.ABSTRACT;
        } else {
            return ClassType.CLASS;
        }
    }

    List<FieldData> getFields(Class<?> c) {
        List<FieldData> fields = new ArrayList<>();
        for (Field f : c.getDeclaredFields()) {
            fields.add(new FieldData(f.getName(), f.getType().getSimpleName()));
        }
        return fields;
    }

    List<MethodData> getMethods(Class<?> c) {
        List<MethodData> methods = new ArrayList<>();
        for (Method method : c.getDeclaredMethods()) {
            if (!method.isSynthetic()) {
                methods.add(new MethodData(method.getName(), method.getReturnType().getSimpleName()));
            }
        }
        return methods;
    }

    List<Link> getFieldDependencies(Class<?> c, List<Class<?>> javaClasses) {
        List<Link> links = new ArrayList<>();
        for (Field field : c.getDeclaredFields()) {
            Class<?> fieldType = field.getType();
            if (javaClasses.contains(fieldType)) {
                links.add(new Link(c.getSimpleName(), fieldType.getSimpleName(), LinkType.DEPENDENCY));
            }
        }
        return links;
    }

    List<Link> getMethodDependencies(Class<?> c, List<Class<?>> javaClasses) {
        List<Link> links = new ArrayList<>();
        for (Method method : c.getDeclaredMethods()) {
            Class<?> returnType = method.getReturnType();
            if (javaClasses.contains(returnType)) {
                links.add(new Link(c.getSimpleName(), returnType.getSimpleName(), LinkType.DEPENDENCY));
            }
            for (Parameter param : method.getParameters()) {
                Class<?> paramType = param.getType();
                if (javaClasses.contains(paramType)) {
                    links.add(new Link(c.getSimpleName(), paramType.getSimpleName(), LinkType.DEPENDENCY));
                }
            }
        }
        return links;
    }

    DiagramData process(List<Class<?>> javaClasses) {
        // we're going to process the classes here to build up the class data
        List<ClassData> classData = new ArrayList<>();
        Set<Link> links = new HashSet<>();

        for (Class<?> c : javaClasses) {
            String className = c.getSimpleName();
            ClassType classType = getClassType(c);
            List<FieldData> fields = getFields(c);
            List<MethodData> methods = getMethods(c);
            classData.add(new ClassData(className, classType, fields, methods));
            links.addAll(getSuperclasses(c, javaClasses));
            links.addAll(getFieldDependencies(c, javaClasses));
            links.addAll(getMethodDependencies(c, javaClasses));
        }
        return new DiagramData(classData, links);
    }


    public static void main(String[] args) {
        List<Class<?>> classes = new ArrayList<>();
        // add in all the classes we wish to generate UML for
        classes.add(MyShape.class);
        classes.add(MyCircle.class);
        classes.add(MyCircle.InnerStatic.class);
        classes.add(MyEllipse.class);
        classes.add(Connector.class);
        System.out.println(classes);
        System.out.println();
        DiagramData dd = new ProcessClasses().process(classes);
        System.out.println(dd);
        System.out.println();
        for (ClassData cd : dd.classes()) {
            System.out.println(cd);
        }
        System.out.println();
        for (Link l : dd.links()) {
            System.out.println(l);
        }
    }
}
