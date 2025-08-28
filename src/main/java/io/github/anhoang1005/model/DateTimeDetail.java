package io.github.anhoang1005.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DateTimeDetail {
    private String value;
    private String pattern;
}
