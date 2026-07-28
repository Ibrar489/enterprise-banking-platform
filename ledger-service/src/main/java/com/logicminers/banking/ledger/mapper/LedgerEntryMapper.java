package com.logicminers.banking.ledger.mapper;

import com.logicminers.banking.ledger.dto.request.CreateLedgerEntryRequest;
import com.logicminers.banking.ledger.dto.response.LedgerEntryResponse;
import com.logicminers.banking.ledger.entity.LedgerEntry;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LedgerEntryMapper {

    LedgerEntry toEntity(CreateLedgerEntryRequest request);

    LedgerEntryResponse toResponse(LedgerEntry entry);

}