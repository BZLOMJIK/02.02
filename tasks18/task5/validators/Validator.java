package lesson18.task5.validators;

import lesson18.task5.exceptions.ValidateException;

public interface Validator {
    void validate(String value) throws ValidateException;
}
