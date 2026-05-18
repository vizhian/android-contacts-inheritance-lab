package ru.yandex.practicum.contacts.presentation.filter.model;

import androidx.annotation.NonNull;

import ru.yandex.practicum.contacts.presentation.base.ContactsOrderTypeUi;

public class FilterContactTypeUi extends ContactsOrderTypeUi {


    public FilterContactTypeUi(@NonNull String type, boolean isSelected) {
        super(type, isSelected);
    }

    @Override
    public String createLogMessage() {
        return "Выбран фильтр: " + super.getType();
    }
}
