package com.test.lib;

import static javax.tools.Diagnostic.Kind.ERROR;

import com.google.auto.service.AutoService;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;

import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.Filer;
import javax.annotation.processing.ProcessingEnvironment;
import javax.annotation.processing.Processor;
import javax.annotation.processing.RoundEnvironment;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.annotation.processing.SupportedSourceVersion;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.lang.model.util.Elements;
import javax.lang.model.util.Types;
import javax.tools.JavaFileObject;

//@SupportedSourceVersion(SourceVersion.RELEASE_8)
//@SupportedAnnotationTypes({
//
//})
@AutoService(Processor.class)
public class JsonAnnotationProcessor extends AbstractProcessor {

    private Elements mElementUtils;
    private Types mTypeUtils;
    private Filer mFiler;
    private HashMap<String, JsonObjectHolder> mJsonObjectMap;
    private ServiceLoader<Processor> mLoader;

    @Override
    public synchronized void init(ProcessingEnvironment env) {
        super.init(env);

        mElementUtils = env.getElementUtils();
        mTypeUtils = env.getTypeUtils();
        mFiler = env.getFiler();
        mJsonObjectMap = new HashMap<>();
        mLoader = ServiceLoader.load(Processor.class);
    }

    @Override
    public Set<String> getSupportedAnnotationTypes() {
        Set<String> supportTypes = new LinkedHashSet<>();
        for (Processor processor : mLoader) {
            supportTypes.addAll(processor.getSupportedAnnotationTypes());
        }
        return supportTypes;
    }

    @Override
    public SourceVersion getSupportedSourceVersion() {
        return SourceVersion.latestSupported();
    }

    @Override
    public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment env) {
        try {
            for (TypeElement annotation : annotations) {
                Set<? extends Element> elements = env.getElementsAnnotatedWith(annotation);
                for (Element element : elements) {
                    // 解析注解并生成代码
                    processElement(element);
                }

                for (Map.Entry<String, JsonObjectHolder> entry : mJsonObjectMap.entrySet()) {
                    String fqcn = entry.getKey();
                    JsonObjectHolder jsonObjectHolder = entry.getValue();

                    if (!jsonObjectHolder.fileCreated) {
                        jsonObjectHolder.fileCreated = true;

                        try {
                            JavaFileObject jfo = mFiler.createSourceFile(fqcn);
                            Writer writer = jfo.openWriter();
                            writer.write(new ObjectMapperInbject(jsonObjectHolder).getJavaClassFile());
                            writer.flush();
                            writer.close();
                        } catch (IOException e) {
                            error(fqcn, "Exception occurred while attempting to write injector for type %s. Exception message: %s", fqcn, e.getMessage());
                        }
                    }
                }
            }
            return true;
        } catch (Throwable e) {
            StringWriter stackTrace = new StringWriter();
            e.printStackTrace(new PrintWriter(stackTrace));
            error("Exception while processing Json classes. Stack trace incoming:\n%s", stackTrace.toString());
            return false;
        }
    }

    private void error(String message, Object... args) {
        processingEnv.getMessager().printMessage(ERROR, String.format(message, args));
    }

    private void processElement(Element element) {
    }
}