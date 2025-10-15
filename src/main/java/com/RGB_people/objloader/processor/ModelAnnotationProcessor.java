package com.RGB_people.threedmodellib.processor;

import com.RGB_people.threedmodellib.annotation.*;
import com.RGB_people.threedmodellib.template.ClassTemplates;

import javax.annotation.processing.*;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.tools.JavaFileObject;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@SupportedAnnotationTypes({
    "com.RGB_people.threedmodellib.annotation.Model3D",
    "com.RGB_people.threedmodellib.annotation.AnimatedEntity",
    "com.RGB_people.threedmodellib.annotation.AnimatedItem",
    "com.RGB_people.threedmodellib.annotation.AnimatedBlock",
    "com.RGB_people.threedmodellib.annotation.AnimatedArmor",
    "com.RGB_people.threedmodellib.annotation.AnimatedTool",
    "com.RGB_people.threedmodellib.annotation.AnimatedGUI"
})
@SupportedSourceVersion(SourceVersion.RELEASE_17)
public class ModelAnnotationProcessor extends AbstractProcessor {

    @Override
    public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
        for (TypeElement annotation : annotations) {
            for (Element element : roundEnv.getElementsAnnotatedWith(annotation)) {
                processAnnotation(element, annotation.getSimpleName().toString());
            }
        }
        return true;
    }

    private void processAnnotation(Element element, String annotationName) {
        switch (annotationName) {
            case "Model3D" -> generateFromModel3D(element);
            case "AnimatedEntity" -> generateFromAnimatedEntity(element);
            case "AnimatedItem" -> generateFromAnimatedItem(element);
            case "AnimatedBlock" -> generateFromAnimatedBlock(element);
            case "AnimatedArmor" -> generateFromAnimatedArmor(element);
            case "AnimatedTool" -> generateFromAnimatedTool(element);
            case "AnimatedGUI" -> generateFromAnimatedGUI(element);
        }
    }

    private void generateFromModel3D(Element element) {
        Model3D annotation = element.getAnnotation(Model3D.class);
        Map<String, String> params = createBaseParams(element, annotation.name(), annotation.registryName());
        params.put("modelFormat", annotation.modelFormat().name());
        params.put("contentType", annotation.contentType().name());
        params.put("modelPath", annotation.modelPath());
        params.put("texturePath", annotation.texturePath());
        params.put("displayName", annotation.displayName());
        params.put("creativeTab", annotation.creativeTab());
        params.put("scale", String.valueOf(annotation.scale()));
        params.put("rotationX", String.valueOf(annotation.rotationX()));
        params.put("rotationY", String.valueOf(annotation.rotationY()));
        params.put("rotationZ", String.valueOf(annotation.rotationZ()));

        String sourceCode = ClassTemplates.generateModel3DClass(params);
        writeClassFile(params.get("package") + "." + params.get("className"), sourceCode);
    }

    private void generateFromAnimatedEntity(Element element) {
        AnimatedEntity annotation = element.getAnnotation(AnimatedEntity.class);
        Map<String, String> params = createBaseParams(element, annotation.name(), annotation.registryName());
        params.put("modelPath", annotation.modelPath());
        params.put("texturePath", annotation.texturePath());
        params.put("displayName", annotation.displayName());
        params.put("creativeTab", annotation.creativeTab());
        params.put("modelFormat", annotation.modelFormat().name());
        params.put("width", String.valueOf(annotation.width()));
        params.put("height", String.valueOf(annotation.height()));
        params.put("health", String.valueOf(annotation.health()));
        params.put("speed", String.valueOf(annotation.speed()));
        params.put("attackDamage", String.valueOf(annotation.attackDamage()));
        params.put("aiClass", annotation.aiClass());
        params.put("movementAnimation", annotation.movementAnimation());
        params.put("idleAnimation", annotation.idleAnimation());
        params.put("hurtAnimation", annotation.hurtAnimation());
        params.put("deathAnimation", annotation.deathAnimation());

        // Process AI goals and targets
        params.put("aiGoals", String.join(",", annotation.aiGoals()));
        params.put("aiTargets", String.join(",", annotation.aiTargets()));

        // Process animation actions
        StringBuilder animationActionsBuilder = new StringBuilder();
        for (com.RGB_people.threedmodellib.format.AnimationAction action : annotation.animationActions()) {
            animationActionsBuilder.append(String.format(
                "new AnimationAction(\"%s\", \"%s\", %.1ff, %b, \"%s\", \"%s\"),",
                action.action(), action.animation(), action.speed(), action.loop(), action.sound(), action.particle()
            ));
        }
        params.put("animationActions", animationActionsBuilder.toString());

        String sourceCode = ClassTemplates.generateAnimatedEntityClass(params);
        writeClassFile(params.get("package") + "." + params.get("className"), sourceCode);
    }

    private void generateFromAnimatedItem(Element element) {
        AnimatedItem annotation = element.getAnnotation(AnimatedItem.class);
        Map<String, String> params = createBaseParams(element, annotation.name(), annotation.registryName());
        params.put("modelPath", annotation.modelPath());
        params.put("texturePath", annotation.texturePath());
        params.put("displayName", annotation.displayName());
        params.put("creativeTab", annotation.creativeTab());
        params.put("modelFormat", annotation.modelFormat().name());
        params.put("maxStackSize", String.valueOf(annotation.maxStackSize()));
        params.put("durability", String.valueOf(annotation.durability()));
        params.put("foil", String.valueOf(annotation.foil()));
        params.put("handScale", String.valueOf(annotation.handScale()));
        params.put("groundScale", String.valueOf(annotation.groundScale()));
        params.put("guiScale", String.valueOf(annotation.guiScale()));

        // Process animation actions
        StringBuilder animationActionsBuilder = new StringBuilder();
        for (com.RGB_people.threedmodellib.format.AnimationAction action : annotation.animationActions()) {
            animationActionsBuilder.append(String.format(
                "new AnimationAction(\"%s\", \"%s\", %.1ff, %b, \"%s\", \"%s\"),",
                action.action(), action.animation(), action.speed(), action.loop(), action.sound(), action.particle()
            ));
        }
        params.put("animationActions", animationActionsBuilder.toString());

        String sourceCode = ClassTemplates.generateAnimatedItemClass(params);
        writeClassFile(params.get("package") + "." + params.get("className"), sourceCode);
    }

    private void generateFromAnimatedBlock(Element element) {
        AnimatedBlock annotation = element.getAnnotation(AnimatedBlock.class);
        Map<String, String> params = createBaseParams(element, annotation.name(), annotation.registryName());
        params.put("modelPath", annotation.modelPath());
        params.put("texturePath", annotation.texturePath());
        params.put("displayName", annotation.displayName());
        params.put("creativeTab", annotation.creativeTab());
        params.put("modelFormat", annotation.modelFormat().name());
        params.put("lightLevel", String.valueOf(annotation.lightLevel()));
        params.put("transparent", String.valueOf(annotation.transparent()));
        params.put("emissive", String.valueOf(annotation.emissive()));
        params.put("idleAnimation", annotation.idleAnimation());
        params.put("autoPlayIdle", String.valueOf(annotation.autoPlayIdle()));

        // Process animation actions
        StringBuilder animationActionsBuilder = new StringBuilder();
        for (com.RGB_people.threedmodellib.format.AnimationAction action : annotation.animationActions()) {
            animationActionsBuilder.append(String.format(
                "new AnimationAction(\"%s\", \"%s\", %.1ff, %b, \"%s\", \"%s\"),",
                action.action(), action.animation(), action.speed(), action.loop(), action.sound(), action.particle()
            ));
        }
        params.put("animationActions", animationActionsBuilder.toString());

        String sourceCode = ClassTemplates.generateAnimatedBlockClass(params);
        writeClassFile(params.get("package") + "." + params.get("className"), sourceCode);
    }

    private void generateFromAnimatedArmor(Element element) {
        AnimatedArmor annotation = element.getAnnotation(AnimatedArmor.class);
        Map<String, String> params = createBaseParams(element, annotation.name(), annotation.registryName());
        params.put("modelPath", annotation.modelPath());
        params.put("texturePath", annotation.texturePath());
        params.put("displayName", annotation.displayName());
        params.put("creativeTab", annotation.creativeTab());
        params.put("modelFormat", annotation.modelFormat().name());
        params.put("armorMaterial", annotation.armorMaterial());
        params.put("slot", annotation.slot());
        params.put("durability", String.valueOf(annotation.durability()));
        params.put("protection", String.valueOf(annotation.protection()));
        params.put("toughness", String.valueOf(annotation.toughness()));
        params.put("scale", String.valueOf(annotation.scale()));
        params.put("offsetX", String.valueOf(annotation.offsetX()));
        params.put("offsetY", String.valueOf(annotation.offsetY()));
        params.put("offsetZ", String.valueOf(annotation.offsetZ()));

        // Process animation actions
        StringBuilder animationActionsBuilder = new StringBuilder();
        for (com.RGB_people.threedmodellib.format.AnimationAction action : annotation.animationActions()) {
            animationActionsBuilder.append(String.format(
                "new AnimationAction(\"%s\", \"%s\", %.1ff, %b, \"%s\", \"%s\"),",
                action.action(), action.animation(), action.speed(), action.loop(), action.sound(), action.particle()
            ));
        }
        params.put("animationActions", animationActionsBuilder.toString());

        String sourceCode = ClassTemplates.generateAnimatedArmorClass(params);
        writeClassFile(params.get("package") + "." + params.get("className"), sourceCode);
    }

    private void generateFromAnimatedTool(Element element) {
        AnimatedTool annotation = element.getAnnotation(AnimatedTool.class);
        Map<String, String> params = createBaseParams(element, annotation.name(), annotation.registryName());
        params.put("modelPath", annotation.modelPath());
        params.put("texturePath", annotation.texturePath());
        params.put("displayName", annotation.displayName());
        params.put("creativeTab", annotation.creativeTab());
        params.put("modelFormat", annotation.modelFormat().name());
        params.put("toolType", annotation.toolType());
        params.put("material", annotation.material());
        params.put("attackDamage", String.valueOf(annotation.attackDamage()));
        params.put("attackSpeed", String.valueOf(annotation.attackSpeed()));
        params.put("durability", String.valueOf(annotation.durability()));
        params.put("handScale", String.valueOf(annotation.handScale()));
        params.put("guiScale", String.valueOf(annotation.guiScale()));
        params.put("groundScale", String.valueOf(annotation.groundScale()));

        // Process animation actions
        StringBuilder animationActionsBuilder = new StringBuilder();
        for (com.RGB_people.threedmodellib.format.AnimationAction action : annotation.animationActions()) {
            animationActionsBuilder.append(String.format(
                "new AnimationAction(\"%s\", \"%s\", %.1ff, %b, \"%s\", \"%s\"),",
                action.action(), action.animation(), action.speed(), action.loop(), action.sound(), action.particle()
            ));
        }
        params.put("animationActions", animationActionsBuilder.toString());

        String sourceCode = ClassTemplates.generateAnimatedToolClass(params);
        writeClassFile(params.get("package") + "." + params.get("className"), sourceCode);
    }

    private void generateFromAnimatedGUI(Element element) {
        AnimatedGUI annotation = element.getAnnotation(AnimatedGUI.class);
        Map<String, String> params = createBaseParams(element, annotation.name(), "threedmodellib:" + annotation.name());
        params.put("modelPath", annotation.modelPath());
        params.put("texturePath", annotation.texturePath());
        params.put("displayName", annotation.displayName());
        params.put("modelFormat", annotation.modelFormat().name());
        params.put("width", String.valueOf(annotation.width()));
        params.put("height", String.valueOf(annotation.height()));
        params.put("containerType", annotation.containerType());
        params.put("guiScale", String.valueOf(annotation.guiScale()));
        params.put("rotationSpeed", String.valueOf(annotation.rotationSpeed()));
        params.put("interactiveModel", String.valueOf(annotation.interactiveModel()));

        // Process animation actions
        StringBuilder animationActionsBuilder = new StringBuilder();
        for (com.RGB_people.threedmodellib.format.AnimationAction action : annotation.animationActions()) {
            animationActionsBuilder.append(String.format(
                "new AnimationAction(\"%s\", \"%s\", %.1ff, %b, \"%s\", \"%s\"),",
                action.action(), action.animation(), action.speed(), action.loop(), action.sound(), action.particle()
            ));
        }
        params.put("animationActions", animationActionsBuilder.toString());

        String sourceCode = ClassTemplates.generateAnimatedGUIClass(params);
        writeClassFile(params.get("package") + "." + params.get("className"), sourceCode);
    }

    private Map<String, String> createBaseParams(Element element, String name, String registryName) {
        Map<String, String> params = new HashMap<>();
        params.put("package", processingEnv.getElementUtils().getPackageOf(element).toString());
        params.put("className", element.getSimpleName() + "Generated");

        // Extract mod ID from registry name (format: "modid:name")
        String modId = registryName.split(":")[0];
        params.put("modId", modId);
        params.put("name", name);
        params.put("registryName", registryName);

        return params;
    }

    private void writeClassFile(String className, String sourceCode) {
        try {
            JavaFileObject file = processingEnv.getFiler().createSourceFile(className);
            try (PrintWriter writer = new PrintWriter(file.openWriter())) {
                writer.write(sourceCode);
            }
            System.out.println("Generated: " + className);
        } catch (IOException e) {
            processingEnv.getMessager().printMessage(
                javax.tools.Diagnostic.Kind.ERROR,
                "Failed to generate class: " + e.getMessage()
            );
        }
    }

    @Override
    public SourceVersion getSupportedSourceVersion() {
        return SourceVersion.latestSupported();
    }
}
