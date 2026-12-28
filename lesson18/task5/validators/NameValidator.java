package validators;

import exceptions.ValidateNameException;

public class NameValidator implements Validator {
    @Override
    public void validate(String name) throws ValidateNameException {
        if (name == null || name.isBlank()) {
            throw new ValidateNameException("Имя не должно быть пустым");
        }
    }
}
