package lesson18.task5.validators;

import lesson18.task5.exceptions.ValidateException;
import lesson18.task5.exceptions.ValidateNameException;

public class NameValidator implements Validator {

    @Override
    public void validate(final String name) throws ValidateException {
        if (name == null || name.isBlank()) {
            throw new ValidateNameException("Имя не должно быть пустым");
        }
    }
}
