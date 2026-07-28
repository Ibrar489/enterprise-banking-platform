package com.logicminers.banking.ledger.mapper;

import com.logicminers.banking.ledger.dto.request.CreateJournalRequest;
import com.logicminers.banking.ledger.dto.response.JournalResponse;
import com.logicminers.banking.ledger.entity.Journal;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface JournalMapper {

    Journal toEntity(CreateJournalRequest request);

    JournalResponse toResponse(Journal journal);

}