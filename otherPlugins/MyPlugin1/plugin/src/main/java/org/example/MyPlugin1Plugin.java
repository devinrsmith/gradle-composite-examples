package org.example;

import org.gradle.api.Project;
import org.gradle.api.Plugin;
import org.gradle.api.invocation.Gradle;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple 'hello world' plugin.
 */
public class MyPlugin1Plugin implements Plugin<Project> {
    public void apply(final Project project) {
        final Project rootProject = project.getRootProject();
        final List<String> parents = new ArrayList<>();
        Project current = project;
        while (current.getParent() != null) {
            current = current.getParent();
            parents.add(current.getDisplayName());
        }
        final String message;
        {
            String m = "Hello from plugin 'org.example.greeting' and " + project.getDisplayName() + " with parents [" + String.join(", ", parents) + "]";
            final Gradle gradleParent = project.getGradle().getParent();
            if (gradleParent != null) {
                m += " and gradle " + gradleParent;
            }
            message = m;
        }

        // Register a task
        project.getTasks().register("greeting", task -> {

            task.setGroup("compositeExample");
            task.doLast(s -> System.out.println(message));
        });
    }
}
