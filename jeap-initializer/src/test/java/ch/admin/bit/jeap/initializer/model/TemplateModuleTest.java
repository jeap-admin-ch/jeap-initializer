package ch.admin.bit.jeap.initializer.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class TemplateModuleTest {

    @Test
    void getModuleParameters_whenNull_returnsEmptyList() {
        TemplateModule templateModule = new TemplateModule("kafka", "Kafka", "desc", null);

        assertThat(templateModule.getModuleParameters()).isEmpty();
    }
}
