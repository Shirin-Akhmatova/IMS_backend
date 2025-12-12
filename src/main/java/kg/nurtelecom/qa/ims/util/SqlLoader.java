package kg.nurtelecom.qa.ims.util;

import org.springframework.stereotype.Component;
import org.springframework.core.io.ResourceLoader;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;


@Component
public class SqlLoader {

    private final ResourceLoader resourceLoader;

    public SqlLoader(ResourceLoader resourceLoader) {
        this.resourceLoader = resourceLoader;
    }

    public String load(String path) {
        try {
            Resource resource = resourceLoader.getResource("classpath:" + path);
            return resource.getContentAsString(StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load SQL: " + path, e);
        }
    }
}
