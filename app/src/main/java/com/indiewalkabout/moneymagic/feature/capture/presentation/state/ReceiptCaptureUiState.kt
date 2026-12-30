package com.indiewalkabout.moneymagic.feature.capture.presentation.state

import com.indiewalkabout.moneymagic.feature.capture.domain.model.ReceiptDocumentType
import com.indiewalkabout.moneymagic.feature.capture.domain.model.ReceiptDraft
import com.indiewalkabout.moneymagic.feature.capture.domain.model.ReceiptOcrResult
import com.indiewalkabout.moneymagic.feature.capture.model.ReceiptCaptureError
import com.indiewalkabout.moneymagic.feature.capture.model.ReceiptScanDiagnostics

data class ReceiptCaptureUiState(
    val isScanning: Boolean = false,
    val draft: ReceiptDraft? = null,
    val rawText: String = "",
    val ocrResult: ReceiptOcrResult? = null,
    val documentType: ReceiptDocumentType = ReceiptDocumentType.Unknown,
    val diagnostics: ReceiptScanDiagnostics? = null,
    val errorMessage: ReceiptCaptureError? = null,
)
