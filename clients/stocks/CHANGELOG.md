# Changelog

## 1.1.0 - 2026-12-01

### Added (2)

#### REST API

- `bstocksCorporateActionRecords()` (`GET /sapi/v1/bstocks/corp-action/history`)
- `corporateActionRecords()` (`GET /sapi/v1/equity/corp-action/history`)

### Changed (11)

#### REST API

- Added parameter `tokenizedAssetSettleWalletType`
  - affected methods:
    - `placeEquityOrder()` (`POST /sapi/v1/equity/order/place`)
    - `tokenizedMint()` (`POST /sapi/v1/equity/tokenized/mint`)
    - `tokenizedRedeem()` (`POST /sapi/v1/equity/tokenized/redeem`)
- Modified response for `tokenizedConvertStatus()` (`GET /sapi/v1/equity/tokenized/convert-status`):
  - property `tokenizedAssetSettleWalletType` added

- Modified response for `tokenizedConvertHistory()` (`GET /sapi/v1/equity/tokenized/history`):
  - `rows`.items: property `tokenizedAssetSettleWalletType` added
  - `rows`.items: item property `tokenizedAssetSettleWalletType` added

- Modified response for `tokenizedMint()` (`POST /sapi/v1/equity/tokenized/mint`):
  - property `tokenizedAssetSettleWalletType` added

- Modified response for `tokenizedRedeem()` (`POST /sapi/v1/equity/tokenized/redeem`):
  - property `tokenizedAssetSettleWalletType` added

- Added response field `tokenizedAssetSettleWalletType`
  - affected events:
    - `tokenizedConvertStatusResponse`
    - `tokenizedMintResponse`
    - `tokenizedRedeemResponse`
- Modified response field `rows`:
  - items: property `tokenizedAssetSettleWalletType` added
  - items: item property `tokenizedAssetSettleWalletType` added
  - affected events:
    - `tokenizedConvertHistoryResponse`
- Added response schema `bstocksCorporateActionRecordsResponse`
- Added response schema `corporateActionRecordsResponse`

#### WebSocket Streams

- Modified response for `priceStream()` (`price` stream):
  - `rates`.items: property `lrc` added
  - `rates`.items: property `prc` added
  - `rates`.items: item property `lrc` added
  - `rates`.items: item property `prc` added

- Modified response field `rates`:
  - items: property `lrc` added
  - items: property `prc` added
  - items: item property `lrc` added
  - items: item property `prc` added
  - affected events:
    - `priceStreamResponse`

## 1.0.1 - 2026-10-01

- Update parent pom to 1.1.4

## 1.0.0 - 2026-08-17

- Initial release
