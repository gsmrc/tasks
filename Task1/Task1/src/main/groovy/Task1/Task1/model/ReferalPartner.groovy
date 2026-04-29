package Task1.Task1.model

import groovy.transform.Canonical
import lombok.AllArgsConstructor
import lombok.Data
import lombok.NoArgsConstructor
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document


@Document
@Canonical
class ReferalPartner {
    @Id
    public String id;
    public  List<Long> codes;
    public String name;
}
