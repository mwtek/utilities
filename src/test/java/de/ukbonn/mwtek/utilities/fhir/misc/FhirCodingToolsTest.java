package de.ukbonn.mwtek.utilities.fhir.misc;


import org.hl7.fhir.r4.model.CodeableConcept;
import org.hl7.fhir.r4.model.Coding;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class FhirCodingToolsTest {

    @Test
    void isCodeInAnyCodeableConcepts() {

        List<CodeableConcept> codeableConcepts = List.of(
                new CodeableConcept(new Coding("System", "CODE-A", "display")),
                new CodeableConcept(new Coding("System", "CODE-B", "display"))
                        .addCoding(new Coding("System", "CODE-C", "display"))
        );

        List<String> matchcodes = List.of("CODE-X", "CODE-C");

        boolean result = FhirCodingTools.isCodeInAnyCodeableConcepts(codeableConcepts, matchcodes);

        assertThat(result).isTrue();
    }
}