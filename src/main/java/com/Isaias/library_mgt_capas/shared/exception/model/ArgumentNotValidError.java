package com.Isaias.library_mgt_capas.shared.exception.model;

import java.util.List;
import java.util.Map;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class ArgumentNotValidError extends  ErrorResponse {

    private Map<String, List<String>> validationErrors;
}
