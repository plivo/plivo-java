# Change Log

## [5.52.0](https://github.com/plivo/plivo-java/tree/v5.52.0) (2026-12-16)
**Feature - Auth+ for 10DLC brands**
- Added `Brand.authplusTrigger(id).businessContactEmail(email).update()` to start Auth+ for a brand, and `Brand.authplusResender(id).update()` to resend the PIN email
- Added `getAuthplusStatus()` and `getBusinessContactEmail()` to brands in List responses, and to `getBrand()` in Get responses
- Added optional `authplusStatus` filter to `Brand.lister()`

## [5.51.1](https://github.com/plivo/plivo-java/tree/v5.51.1) (2026-11-19)
**Fix - V3 signature validation for WebSocket URLs**
- `validateSignatureV3` and `computeSignatureV3` now accept `ws://` and `wss://` URLs, so the signature sent on audio stream WebSocket connections can be validated
- Keep an explicit port in the signed URL, matching how Plivo signs it
- Fix a crash for GET URLs without query parameters and for query strings with a repeated key (the first value is used)
- Compare the HTTP method by value, so a `"GET"` that is not a string literal is handled as GET

## [5.51.0](https://github.com/plivo/plivo-java/tree/v5.51.0) (2026-08-19)
**Feature - Caller Reputation profile-first API**
- Added optional `enable_caller_reputation`, `caller_reputation_carriers`, `url` and `method` fluent-builder params to `ProfileUpdater`, serialized to the matching wire keys on Profile update
- `caller_reputation_carriers` accepts the customer-facing carrier keys `"at&t"`, `"t-mobile"` and `"verizon"` (case-insensitive on the API side)
- Single profile-level callback URL replaces the earlier per-carrier `callbacks` map; Update Number is now attach-only for CR and never registers a new business
- Backward-compatible additive builder methods

## [5.50.0](https://github.com/plivo/plivo-java/tree/v5.50.0) (2026-07-28)
**Feature - Toll-free verification terms, privacy, opt-in and help fields**
- Added optional `termsAndConditionsLink`, `privacyPolicyLink`, `optinMessage` and `helpMessage` parameters to the toll-free verification create and update methods

## [5.49.0](https://github.com/plivo/plivo-java/tree/v5.49.0) (2026-06-11)
**Feature - complianceApplicationId on phone number buy**
- Added an optional `complianceApplicationId` builder param to `PhoneNumberCreator`, serialized to the `compliance_application_id` wire param on phone number buy
- Lets regulated numbers (e.g. India) be purchased with an approved regulatory compliance application linked at purchase time
- Backward-compatible additive builder method

## [5.48.1](https://github.com/plivo/plivo-java/tree/v5.48.1) (2026-05-26)
**Feature - Profile API DBA field support**
- Added Doing Business As (DBA) field support to Profile API

**Feature - Expose sub_account_name on Number resource**
- Added `subAccountName` field and `getSubAccountName()` getter to the `Number` resource, surfacing the subaccount's name alongside the existing `subAccount` (auth_id) on rented number listing and get APIs

## [5.48.0](https://github.com/plivo/plivo-java/tree/v5.48.0) (2026-05-07)
**Fix - Jackson 2.20+ compatibility (Spring Boot 3.5.13+ / Spring Boot 4)**
- Replaced removed `PropertyNamingStrategy.SNAKE_CASE` constant with `PropertyNamingStrategies.SNAKE_CASE`, which exists in Jackson 2.12+
- Added explicit `jackson-databind` dependency to guarantee the required Jackson version at runtime
- Upgraded `retrofit` and `converter-jackson` from 2.2.0 to 2.12.0 to align with modern OkHttp 4.x and pull in 9 years of accumulated bug/security fixes
- Fixes [#311](https://github.com/plivo/plivo-java/issues/311): `NoSuchFieldError` on `PlivoClient` init when consumers bring Jackson >= 2.20

## [5.47.0](https://github.com/plivo/plivo-java/tree/v5.47.0) (2026-04-08)
**Feature - PhoneNumber Compliance API support**
- Added `PhoneNumberComplianceRequirement` resource with `lister()` for discovering compliance requirements by country, number type, and user type
- Added `PhoneNumberCompliance` resource with `creator()`, `getter()`, `lister()`, `updater()`, `deleter()` for compliance applications
- Added `PhoneNumberComplianceLinkCreator` for bulk linking phone numbers to accepted compliance applications
- Added PATCH support via Retrofit `@HTTP` annotation for compliance application updates
- Added `compliances` field to `ListResponse` for non-standard list response key
- Create and update operations support multipart file uploads for compliance documents

## [5.46.7](https://github.com/plivo/plivo-java/tree/v5.46.7) (2026-03-18)
**Feature - Profile Update API additional fields support**
- Added `ein`, `einIssuingCountry`, `altBusinessId`, `altBusinessIdType` parameters to Profile `update` method

## [5.46.6](https://github.com/plivo/plivo-java/tree/v5.46.6) (2026-02-18)
**Feature - Campaign API optional fields support**
- Added `sample3`, `sample4`, `sample5` optional sample message fields to Campaign `creator` and `updater` methods
- Added `termsAndConditionsLink` and `privacyPolicyLink` optional fields to Campaign `creator` and `updater` methods

## [5.46.5](https://github.com/plivo/plivo-java/tree/v5.46.5) (2026-01-20)
**Feature - HA Number support**
- Added `haEnable` optional parameter to `PhoneNumberCreator` for enabling HA functionality during phone number rent
- Added `fallbackNumber` optional field to `PhoneNumberCreationStatus` response

## [5.46.4](https://github.com/plivo/plivo-java/tree/v5.46.4) (2026-01-13)
**Feature - Profile API business_contact_email support**
- Added `businessContactEmail` parameter support to Profile `create` and `update` methods for PUBLIC entity types

## [5.46.3](https://github.com/plivo/plivo-java/tree/v5.46.3) (2025-10-17)
**Feature - Compliance Application rejection_reason field**
- Add `rejection_reason` to Compliance Application GET/LIST/CREATE responses.

## [5.46.2](https://github.com/plivo/plivo-java/tree/v5.46.2) (2025-09-25)
**Feature - Add Campaign Error Description Field**

## [5.46.1](https://github.com/plivo/plivo-java/tree/v5.46.1)(2025-09-25)
**Feature - Campaign Error Desciption Field**

## [5.46.0](https://github.com/plivo/plivo-java/tree/v5.46.0) (2025-04-30)
**Feature - New Param added for Start Recording API.**
- Support `record_channel_type` in Start Recording API and `recordChannelType` in Record XML.

## [5.45.7](https://github.com/plivo/plivo-java/tree/v5.45.7) (2025-04-16)
**Feature - Added the legs param in speak class .**
- supporting paramter legs in speak element .

## [5.45.6](https://github.com/plivo/plivo-java/tree/v5.45.6) (2025-03-03)
**Fix - Upgraded version for okhttp3 package.**
- Upgraded version of the okhttp3 package .

## [5.45.5](https://github.com/plivo/plivo-java/tree/v5.45.5) (2025-02-25)
**Enhancement - Supporting parameter_name in WhatsApp Template .**
- Supporting parameter_name in WhatsApp Template .

## [5.45.4](https://github.com/plivo/plivo-java/tree/v5.45.4)(2025-02-18)
**Feature - Throw GeoPermissionException on synchronous geopermissions error**

## [5.45.3](https://github.com/plivo/plivo-java/tree/v5.45.3)(2024-10-23)
**Feature - fraudCheck param in Create, Get and List Session**
- Support for the `fraud_check` parameter in sms verify session request
- Added support for `fraud_check` in GET and LIST verify session

## [5.45.2](https://github.com/plivo/plivo-java/tree/v5.45.2) (2024-10-14)
**Feature - Fix all null returning params in MMS API Responses**
- Fix MMS API parameters returning NULL and match response with Public APIs 
- Change in Code Snippet for List Media using Message UUID

## [5.45.1](https://github.com/plivo/plivo-java/tree/v5.45.1) (2024-10-10)
**Feature - Dtmf param in Create, Get and List Session**
- Support for the `dtmf` parameter in voice verify session request
- Added support for `dtmf` in GET and LIST verify session

## [5.45.0](https://github.com/plivo/plivo-java/tree/v5.45.0) (2024-09-30)
**Feature - Adding new param support for Number Masking session with single party **
- Added `create_session_with_single_party`, `virtual_number_cooloff_period` and `force_pin_authentication` attributes in Masking Session

## [5.44.3](https://github.com/plivo/plivo-java/tree/v5.44.3) (2024-09-06)
**Feature - Adding more attribute on mdr object**
- Added `message_sent_time`, `message_updated_time` and `error-message` on get and list Message API

## [5.44.2](https://github.com/plivo/plivo-java/tree/v5.44.2) (2024-09-06)
**Feature - Adding support for brand_name and app_hash in Create,Get and List Session**
- Added new request param `brand_name`, `code_length` and `app_hash` in create Session API
- Added support for `brand_name`, `code_length` and `app_hash` param in get and list Session response

## [5.44.1](https://github.com/plivo/plivo-java/tree/v5.44.1) (2024-09-03)
**Feature - Adding new element for Audio Stream XML**
- Added `keepCallAlive` element in Audio Stream XML
- 
## [5.44.0](https://github.com/plivo/plivo-java/tree/v5.44.0) (2024-07-11)
**Feature - Adding locale support for Create, Get and List Session API**
- Added new request param `locale` in create Session API
- Added support for `locale` param in get and list Session response

## [5.43.1](https://github.com/plivo/plivo-java/tree/v5.42.1) (2024-05-31)
**Feature - Adding filtering support for List Application API**
- Added new filter param `appName` for list application api

## [5.43.0](https://github.com/plivo/plivo-java/tree/v5.43.0) (2024-05-31)
**Feature - Number Masking Feature Added**
- Number Masking APIs added to create, update, delete and list sessions

## [5.42.0](https://github.com/plivo/plivo-java/tree/v5.42.0) (2024-05-20)
**Feature - Adding support for location whatsapp messages**
- Added new param `location` to [send message API](https://www.plivo.com/docs/sms/api/message#send-a-message) to support location `whatsapp` messages
- Added new param `location` in templates to support location based templated messages

## [5.41.0](https://github.com/plivo/plivo-java/tree/v5.41.0) (2024-05-07)
**Feature - Adding support for interactive whatsapp messages**
- Added new param `interactive` to [send message API](https://www.plivo.com/docs/sms/api/message#send-a-message) to support interactive `whatsapp` messages

## [5.40.0](https://github.com/plivo/plivo-java/tree/v5.40.0) (2023-04-18)
**Feature - Support for dynamic button components when sending a templated WhatsApp message**
- Added new param `payload` in templates to support dynamic payload in templates

## [5.39.1](https://github.com/plivo/plivo-java/tree/v5.39.1) (2024-04-04)
**Feature - add new response fields for LIST and GET brand**
- Added new response params `declined_reasons` for LIST / GET Brand APIs

## [5.39.0](https://github.com/plivo/plivo-java/tree/v5.39.0) (2024-03-13)
**Feature - Import Campaign API**
- Import Campaign API

## [5.38.3](https://github.com/plivo/plivo-java/tree/v5.38.3) (2024-02-28)
**Feature - Log Redaction Enhancement**
-  Added log attribute in GET and List MDR response
-  Change log field from bool to string in send SMS 

## [5.38.2](https://github.com/plivo/plivo-java/tree/v5.38.2) (2024-01-15)
**Feature - Made meta object consistent for List Powerpacks, List Media, List Numbers, List Shortcodes, List Tollfree API**
- Made meta object consistent in API response

## [5.38.1](https://github.com/plivo/plivo-java/tree/v5.38.1) (2023-12-19)
**Feature - Added params for Speak API**
- Added params 'type' for Speak APIs

## [5.38.0](https://github.com/plivo/plivo-java/tree/v5.38.0) (2023-11-30)
**Feature - Added params for GET and LIST Campaign API**
- Added params 'vertical', 'campaign_alias' for GET and LIST Campaign APIs

## [5.37.0](https://github.com/plivo/plivo-java/tree/v5.37.0) (2023-11-29)
**Feature - add new response fields for LIST and GET campaign**
- Added new response params `error_code`, `error_reason` for LIST / GET Campaign APIs

## [5.36.0](https://github.com/plivo/plivo-java/tree/v5.36.0) (2023-11-09)
**Feature - registration_status field**
- Added new param `registration_status` in LIST Campaign APIs


## [5.35.0](https://github.com/plivo/plivo-java/tree/v5.35.0) (2023-11-08)
**Verify Service**
-Added Support for Verify Service Public API'S 
-Create Session API(POST): To create a verify session (2FA). Allowed params recipient, method, channel, callback_url, app_uuid
-Get Session API(GET): To retrieve a particular session
-List Sessions : To retrieve all the sessions
-Validate Session : To validate OTP for a particular session
## [5.34.0](https://github.com/plivo/plivo-java/tree/v5.34.0) (2023-11-03)
**Feature - TollFree Verification API Support**
- API support for Create, Update, Get, Delete and List Tollfree Verification.
- Added New Param `toll_free_sms_verification_id` and `toll_free_sms_verification_order_status `in to the response of the [list all numbers API], [list single number API]
- Added `toll_free_sms_verification_order_status` filter to AccountPhoneNumber - list all my numbers API.

## [5.33.0](https://github.com/plivo/plivo-java/tree/v5.33.0) (2023-10-20)
**Feature - campaign_source field**
- Added new param `campaign_source` in LIST / GET Campaign APIs

## [5.32.0](https://github.com/plivo/plivo-java/tree/v5.32.0) (2023-10-18)
**Feature - Verify Caller Id API support**
- API support for verifying, updating, getting and deleting caller IDs.

## [5.31.1](https://github.com/plivo/plivo-java/tree/v5.31.1) (2023-10-05)
**Feature - WhatsApp message support**
- Version bump

## [5.31.0](https://github.com/plivo/plivo-java/tree/v5.31.0) (2023-10-05)
**Feature - WhatsApp message support**
- Added new params `template`, `template_json_string` and new message_type `whatsapp` to [send message API](https://www.plivo.com/docs/sms/api/message#send-a-message)
- Added  new  `message_states` (`read`), `message_type`(`whatsapp`), `conversation_id`, `conversation_origin`, `conversation_expiry_timestamp` in [list all messages API](https://www.plivo.com/docs/sms/api/message#list-all-messages) and [get message details API](https://www.plivo.com/docs/sms/api/message#retrieve-a-message) response


## [5.30.0](https://github.com/plivo/plivo-java/tree/v5.30.0) (2023-08-25)
**Feature - Added New Param 'carrier_fees', 'carrier_fees_rate', 'destination_network' in Get Message and List Message APIs**
- Added new params on message get and list response

## [5.29.0](https://github.com/plivo/plivo-java/tree/v5.29.0) (2023-08-03)
**Feature - DLT parameters**
- Added new params `DLTEntityID`, `DLTTemplateID`, `DLTTemplateCategory` to the [send message API](https://www.plivo.com/docs/sms/api/message/send-a-message/)
- Added new params `DLTEntityID`, `DLTTemplateID`, `DLTTemplateCategory` to the response for the [list all messages API](https://www.plivo.com/docs/sms/api/message/list-all-messages/) and the [get message details API](https://www.plivo.com/docs/sms/api/message#retrieve-a-message)

## [5.28.0](https://github.com/plivo/plivo-java/tree/v5.28.0) (2023-06-28)
**Feature - Stream API and XML support**
- API support for starting, deleting, getting streams on a live call
- XML creation support for stream element

## [5.27.0](https://github.com/plivo/plivo-java/tree/v5.27.0) (2023-05-02)
**Feature - CNAM Lookup**
- Added New Param `cnam_lookup` in to the response of the [list all numbers API], [list single number API]
- Added `cnam_lookup` filter to AccountPhoneNumber - list all my numbers API.
- Added `cnam_lookup` parameter to buy number[Buy a Phone Number]  to configure CNAM Lookup while buying a US number
- Added `cnam_lookup` parameter to update number[Update an account phone number] to configure CNAM Lookup while buying a US number

## [5.26.0](https://github.com/plivo/plivo-java/tree/v5.26.0) (2023-06-01)
**Feature - Added New Param 'cnam_lookup_number_config' in GetCall and ListCalls**
- Add `cnam_lookup_number_config` to the response for the [retrieve a call details API](https://www.plivo.com/docs/voice/api/call#retrieve-a-call) and the [retreive all call details API](https://www.plivo.com/docs/voice/api/call#retrieve-all-calls)

## [5.25.0](https://github.com/plivo/plivo-java/tree/v5.25.0) (2023-05-29)
- Added `monthly_recording_storage_amount`, `recording_storage_rate`, `rounded_recording_duration`, and `recording_storage_duration` parameters to the response for [get single recording API](https://www.plivo.com/docs/voice/api/recording#retrieve-a-recording) and [get all recordings API](https://www.plivo.com/docs/voice/api/recording#list-all-recordings)
- Added `recording_storage_duration` parameter as a filter option for [get all recordings API](https://www.plivo.com/docs/voice/api/recording#list-all-recordings)

## [5.24.0](https://github.com/plivo/plivo-java/tree/v5.24.0) (2023-05-04)
- Add New Param `renewalDate` to the response of the [list all numbers API], [list single number API]
- Add 5 new filters to AccountPhoneNumber - list all my numbers API:`renewal_date`, `renewal_date__gt`, `renewal_date__gte`,`renewal_date__lt` and `renewal_date__lte` (https://www.plivo.com/docs/numbers/api/account-phone-number#list-all-my-numbers)

## [5.23.0](https://github.com/plivo/plivo-java/tree/v5.23.0) (2023-04-25)
- Add `replacedSender` to the response for the [list all messages API](https://www.plivo.com/docs/sms/api/message/list-all-messages/) and the [get message details API](https://www.plivo.com/docs/sms/api/message#retrieve-a-message)

## [5.22.1](https://github.com/plivo/plivo-java/tree/v5.22.1) (2023-02-23)
**Removed unwanted files from the repo **

## [5.22.0](https://github.com/plivo/plivo-dotnet/tree/v5.22.0) (2023-04-11)
**Feature - Added New Param 'source_ip' in GetCall and ListCalls**
- Add `source_ip` to the response for the [retrieve a call details API](https://www.plivo.com/docs/voice/api/call#retrieve-a-call) and the [retreive all call details API](https://www.plivo.com/docs/voice/api/call#retrieve-all-calls)
 
## [5.21.0](https://github.com/plivo/plivo-java/tree/v5.21.0) (2023-17-03)
- Added New Param `created_at` to the response for the [list all profiles API](https://www.plivo.com/docs/sms/api/10dlc/profile#retrieve-all-profiles) and the [get profile API](https://www.plivo.com/docs/sms/api/10dlc/profile#retrieve-a-specific-profile) and the [list all brands API](https://www.plivo.com/docs/sms/api/10dlc/brand#retrieve-all-brands) and the [get brand API](https://www.plivo.com/docs/sms/api/10dlc/brand#retrieve-a-specific-brand)
and the [list all campaigns API](https://www.plivo.com/docs/sms/api/10dlc/campaign#retrieve-all-campaigns) and the [get campaign API](https://www.plivo.com/docs/sms/api/10dlc/campaign#retrieve-a-specific-campaign)

## [5.20.0](https://github.com/plivo/plivo-java/tree/v5.20.0) (2023-02-23)
- Add `isDomestic` to the response for the [list all messages API](https://www.plivo.com/docs/sms/api/message/list-all-messages/) and the [get message details API](https://www.plivo.com/docs/sms/api/message#retrieve-a-message)

## [5.19.2](https://github.com/plivo/plivo-java/tree/v5.19.2) (2023-02-23)
**Feature - Enhance MDR filtering capabilities **
- Added new fields on MDR object response

## [5.19.1](https://github.com/plivo/plivo-java/tree/v5.19.1) (2022-01-31)
- Add `requesterIP` to the response for the [list all messages API](https://www.plivo.com/docs/sms/api/message/list-all-messages/) and the [get message details API](https://www.plivo.com/docs/sms/api/message#retrieve-a-message)

## [5.18.0](https://github.com/plivo/plivo-java/tree/v5.18.0) (2022-01-23)
**Feature - Update Campaign API**
- Update Campaign API

## [5.17.0](https://github.com/plivo/plivo-java/tree/v5.17.0) (2023-01-18)
**Feature - Add new param(Message Expiry) in Send Message API**
- Added new param(Message Expiry) in Send Message API

## [5.16.0](https://github.com/plivo/plivo-java/tree/v5.16.0) (2022-12-06)
**Feature - Delete Campaign and Brand**
- Delete Campaign and Brand API Endpoints

## [5.15.1](https://github.com/plivo/plivo-java/tree/v5.15.1) (2022-11-04)
**Adding - BrandUsecase API api contract refactor**
- BrandUsecase API contract refactor

## [5.15.0](https://github.com/plivo/plivo-java/tree/v5.15.0) (2022-10-17)
**Feature - BrandUsecase API, 10DLC API Enhancement**
- BrandUsecase API, 10DLC API Enhancement

## [5.14.0](https://github.com/plivo/plivo-java/tree/v5.14.0) (2022-10-14)
**Adding new attributes to Account PhoneNumber object**
-Added 3 new keys to AccountPhoneNumber object:`tendlc_registration_status`, `tendlc_campaign_id` and `toll_free_sms_verification` (https://www.plivo.com/docs/numbers/api/account-phone-number#the-accountphonenumber-object)
-Added 3 new filters to AccountPhoneNumber - list all my numbers API:`tendlc_registration_status`, `tendlc_campaign_id` and `toll_free_sms_verification` (https://www.plivo.com/docs/numbers/api/account-phone-number#list-all-my-numbers)

## [5.13.2](https://github.com/plivo/plivo-java/tree/v5.13.2) (2022-10-12)
**Bug fix on number response**
-MMSEnabled and MMSRate fix on list of all rented numbers,Single rented number,Search number

## [5.13.1](https://github.com/plivo/plivo-java/tree/v5.13.1) (2022-09-28)
**Adding more Attributes to campaign creation as optional params**
-Adding more Attributes to campaign creation as optional params

## [5.13.0](https://github.com/plivo/plivo-java/tree/v5.13.0) (2022-09-01)
**Feature - 10DLC API Support**
- New 10DLC API Support

## [5.12.0](https://github.com/plivo/plivo-java/tree/v5.12.0) (2022-08-08)
**Feature - Token Creation**
- `JWT Token Creation API` added API to create a new JWT token.

## [5.11.0](https://github.com/plivo/plivo-java/tree/v5.11.0) (2022-05-05)
**Feature - List all recordings**
- `fromNumber` and `toNumber` added to filtering param [List all recordings](https://www.plivo.com/docs/voice/api/recording#list-all-recordings)
- `recordMinMemberCount` param added in [Add a participant to a multiparty call using API](https://www.plivo.com/docs/voice/api/multiparty-call/participants#add-a-participant)

## [5.10.0](https://github.com/plivo/plivo-java/tree/v5.10.0) (2022-03-25)
**Feature - DialElement**
- `confirmTimeout` parameter added to [The Dial element](https://www.plivo.com/docs/voice/xml/dial/)

## [5.9.3](https://github.com/plivo/plivo-java/tree/v5.9.3) (2022-03-08)
**Bug fix** 
- Remove unnecessary log lines.

## [5.9.2](https://github.com/plivo/plivo-java/tree/v5.9.2) (2022-02-22)
**ResponseFix - memberAddressAdded**

## [5.9.1](https://github.com/plivo/plivo-java/tree/v5.9.1) (2022-02-04)
**BugFix - MessageCreate**
- Source and Destination number validation

## [5.9.0](https://github.com/plivo/plivo-java/tree/v5.9.0) (2022-02-02)
**Features - MPCCallRecording**
- Parameter change from statusCall to recordingCallback

## [5.8.0](https://github.com/plivo/plivo-java/tree/v5.8.0) (2022-01-05)
**Features - Generic**
- Default log level set to 'NONE'
- Enabled log level to be configurable from customers end

## [5.7.0](https://github.com/plivo/plivo-java/tree/v5.7.0) (2021-12-16)
**Features - SMS**
- 10dlc api support

## [5.6.0](https://github.com/plivo/plivo-java/tree/v5.6.0) (2021-12-14)
**Features - Voice**
- Routing SDK traffic through Akamai endpoints for all the [Voice APIs](https://www.plivo.com/docs/voice/api/overview/)

## [5.5.0](https://github.com/plivo/plivo-java/tree/v5.5.0) (2021-11-25)
**Features - Voice: Multiparty calls**
- The [Add Multiparty Call API](https://www.plivo.com/docs/voice/api/multiparty-call/participants#add-a-participant) allows for greater functionality by accepting options like `start recording audio`, `stop recording audio`, and their HTTP methods.
- [Multiparty Calls](https://www.plivo.com/docs/voice/api/multiparty-call/) now has new APIs to `stop` and `play` audio.

## [5.4.1](https://github.com/plivo/plivo-java/tree/v5.4.1) (2021-11-05)
**Bug Fix**
- [Update Powerpack API](https://www.plivo.com/docs/sms/api/powerpack#update-a-powerpack) response to retrun `number_pool` parameter.

## [5.4.0](https://github.com/plivo/plivo-java/tree/v5.4.0) (2021-10-22)
**Features - Messaging**
- This version includes advancements to the Messaging Interface that deals with the [Send SMS/MMS](https://www.plivo.com/docs/sms/api/message#send-a-message) interface, Creating a standard structure for `request/input` arguments to make implementation easier and incorporating support for the older interface.
 
 Example for [send SMS](https://github.com/plivo/plivo-java#send-a-message)

## [5.3.1](https://github.com/plivo/plivo-java/tree/v5.3.1) (2021-08-26)
- Bug fix on delete methods and powerpack response fix.

## [5.3.0](https://github.com/plivo/plivo-java/tree/v5.3.0) (2021-08-04)
- Add setter methods for voice,language,loop params in Speak Xml element.

## [5.2.1](https://github.com/plivo/plivo-java/tree/v5.2.1) (2021-07-23)
- Update default request timeout value to 5 seconds.

## [5.2.0](https://github.com/plivo/plivo-java/tree/v5.2.0) (2021-07-15)
- Add SDK support for MPC APIs (Voice retry included for APIs) and XML

## [5.1.0](https://github.com/plivo/plivo-java/tree/v5.1.0) (2021-07-14)
- Add Powerpack UUID to the response for the [list all messages API](https://www.plivo.com/docs/sms/api/message/list-all-messages/) and the [get message details API](https://www.plivo.com/docs/sms/api/message#retrieve-a-message).
- Add support for filtering messages by Powerpack UUID has been added to the [list all messages API](https://www.plivo.com/docs/sms/api/message#list-all-messages).

## [5.0.0](https://github.com/plivo/plivo-java/tree/v5.0.0) (2021-07-05)
- **BREAKING**: Remove getTotalCount() method for list MDR.

## [4.15.3](https://github.com/plivo/plivo-java/tree/v4.15.3) (2021-07-05)
- **WARNING**: Remove total_count field from meta data for list MDR response. getTotalCount() for list MDR will return 0.

## [4.15.2](https://github.com/plivo/plivo-java/tree/v4.15.2) (2021-06-07)
- Adds VoiceNetworkGroup to List/Get Call response.

## [4.15.1](https://github.com/plivo/plivo-java/tree/v4.15.1) (2021-04-22)
- Bug Fix for adaptive powerpack feature.

## [4.15.0](https://github.com/plivo/plivo-java/tree/v4.15.0) (2021-02-09)
- Add XML support JDK 11.

## [4.14.0](https://github.com/plivo/plivo-java/tree/v4.14.0) (2020-11-17)
- Add number_priority support for Powerpack API.

## [4.13.0](https://github.com/plivo/plivo-java/tree/v4.13.0) (2020-11-05)
- Add Regulatory Compliance API support.

## [4.12.0](https://github.com/plivo/plivo-java/tree/v4.12.0) (2020-10-30)
- Change lookup API endpoint and response.

## [4.11.1](https://github.com/plivo/plivo-java/tree/v4.11.1) (2020-10-13)
- Add ConferenceUuid & CallState for Get Details of a Call API.

## [4.11.0](https://github.com/plivo/plivo-java/tree/v4.11.0) (2020-10-06)
- Add Lookup API support.

## [4.10.0](https://github.com/plivo/plivo-java/tree/v4.10.0) (2020-09-25)
- Add "publicUri" optional param support for Application API.

## [4.9.0](https://github.com/plivo/plivo-java/tree/v4.9.0) (2020-09-04)
- Add Powerpack for MMS.

## [4.8.0](https://github.com/plivo/plivo-java/tree/v4.8.0) (2020-08-24)
- Add retries to multiple regions for voice requests.

## [4.7.3](https://github.com/plivo/plivo-java/tree/v4.7.3) (2020-08-03)
- Fix Media upload response.

## [4.7.2](https://github.com/plivo/plivo-java/tree/v4.7.2) (2020-06-10)
- Fix Record a Call API by adding optional params.

## [4.7.1](https://github.com/plivo/plivo-java/tree/v4.7.1) (2020-05-15)
- Fix Get Number details API response.

## [4.7.0](https://github.com/plivo/plivo-java/tree/v4.7.0) (2020-05-11)
- Add JWT helper functions.

## [4.6.0](https://github.com/plivo/plivo-java/tree/v4.6.0) (2020-04-29)
- Add V3 signature helper functions.

## [4.5.0](https://github.com/plivo/plivo-java/tree/v4.5.0) (2020-01-29)
- Add application cascade delete support.
- Add post call quality feedback API support.
- Add Tollfree support for Powerpack
- Add Media support.
- Add MMS and Powerpack support.

## [4.4.4](https://github.com/plivo/plivo-java/tree/v4.4.4) (2019-11-19)
- Add GetInput XML support

## [4.4.3](https://github.com/plivo/plivo-java/tree/v4.4.3) (2019-11-06)
- Add SSML support

## [4.4.2](https://github.com/plivo/plivo-java/tree/v4.4.2) (2019-09-16)
- Fix Record a Call API

## [4.4.1](https://github.com/plivo/plivo-java/tree/v4.4.1) (2019-04-12)
- Add PHLO Run getter

## [4.4.0](https://github.com/plivo/plivo-java/tree/v4.4.0) (2019-03-28)
- Add PHLO support
- Add Multi-Party Call triggers

## [4.1.6](https://github.com/plivo/plivo-java/tree/v4.1.6) (2018-11-21)
- Add sub-account cascade delete support.

## [4.3.0-beta-2](https://github.com/plivo/plivo-java/tree/v4.3.0-beta-2) (2018-11-13)
- Fixed Phlo response support.

## [4.3.0-beta-1](https://github.com/plivo/plivo-java/tree/v4.3.0-beta-1) (2018-11-03)
- Add support for filtering live calls by from number, to number and call direction.
- Add hangup party details in get CDR. Add filtering by hangup source and hangup cause code.

## [4.2.0-beta-3](https://github.com/plivo/plivo-java/tree/v4.2.0-beta-3) (2018-10-29)
- Phlo params support
- Phlo and node level execution revamp

## [4.2.0-beta-2](https://github.com/plivo/plivo-java/tree/v4.2.0-beta-2) (2018-10-24)
- Beta release of Phlo
- Live calls filtering

## [4.1.5](https://github.com/plivo/plivo-java/tree/v4.1.5) (2018-11-08)
- fixed the field lookup for hangup source, hangup cause name and hangup cause code in call retrieval.

## [4.1.4](https://github.com/plivo/plivo-java/tree/v4.1.4) (2018-10-23)
- Add support for filtering live calls by from number, to number and call direction.
- Add hangup party details in get CDR. Add filtering by hangup source and hangup cause code.

## [4.2.0-alpha-1](https://github.com/plivo/plivo-java/tree/v4.2.0-alpha-1) (2018-09-05)
- Add Phlo Support. Releasing in Alpha.

## [4.1.3](https://github.com/plivo/plivo-java/tree/v4.1.3) (2018-08-21)
- Add support for fetching queued_call details
- Add powerpack support
- Add Log Incoming Message in resources

## [4.1.0](https://github.com/plivo/plivo-java/tree/v4.1.0) (2018-08-21)
- Added api's for address and identity verification

## [4.0.4](https://github.com/plivo/plivo-java/tree/v4.0.4) (2018-08-15)
- Fixed asynchronous outbound call

## [4.0.3](https://github.com/plivo/plivo-java/tree/v4.0.3) (2018-07-27)
- Add gradle task `fatJar` to create fat jar.
- Fix gradle task `javadocJar`.

## [4.0.2](https://github.com/plivo/plivo-java/tree/v4.0.2) (2018-04-25)
- Fix validate Signature. Supporting URL with Port.
- Add .create(), .get(), .delete(), and other actions to Resource.client(client).
- Add call_state parameter to Call resource.
- Add test classes for DTMF send digits.
- Upgrade gradle to fix travis build.
- Add Examples.

## [4.0.1](https://github.com/plivo/plivo-java/tree/v4.0.1) (2018-02-20)
- Fix #38. The SDK now supports using Subaccounts to make API calls.

## [4.0.0](https://github.com/plivo/plivo-java/tree/v4.0.0) (2018-01-18)
- No changes since Beta 3. Releasing in GA.

## [4.0.0-beta-3](https://github.com/plivo/plivo-java/tree/v4.0.0-beta-3) (2017-11-10)
- Fix #31.
- Support X-Plivo-Signature-V2. Dropped support for V1 signature.

## 4.0.0-beta-2 (2017-10-30)
- Exactly same as 4.0.0-beta-1. As good as a yanked version. No release tag.
- Removed default POM.xml while publishing to Sonatype.
- Available on MavenCentral along with 4.0.0-beta-1.

## [4.0.0-beta-1](https://github.com/plivo/plivo-java/tree/v4.0.0-beta-1) (2017-10-30)
- The new SDK works with both Java 1.8 & 1.9 (JDKs 8 & 9)
- The API interfaces are consistent and guessable
- Handles pagination automatically when listing all objects of a resource

## Other changes
2016-06-02 Added digitsMatchBLeg parameter to Dial XML
2013-10-25 Added stopSpeak()
2013-09-03 Fixed issue with unicode values assigned to API parameters.
