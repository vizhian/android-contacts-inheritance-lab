package ru.yandex.practicum.contacts.presentation.sort;

import androidx.annotation.NonNull;

import ru.yandex.practicum.contacts.presentation.base.ContactsOrderTypeUi;

public class SortTypeUI extends ContactsOrderTypeUi {

    public SortTypeUI(@NonNull String type, boolean isSelected) {
       super(type, isSelected);
    }

    @Override
    public String createLogMessage() {
        return "Выбран тип сортировки: " + super.getType();
    }

}
