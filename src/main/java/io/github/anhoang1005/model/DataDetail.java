package io.github.anhoang1005.model;

import io.github.anhoang1005.enums.DataType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DataDetail {

    private Object value;
    private DataType dataType;
    private String identifier;
}
