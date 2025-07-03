
---

## Endpoints

### 1. Search Polling Stations by Zipcode

**GET** `/search`

#### Query Parameters

| Parameter  | Type   | Required | Default  | Description                        |
|------------|--------|----------|----------|----------------------------------|
| zipcode    | String | Yes      | -        | The zipcode to filter polling stations by. |
| electionId | String | No       | TK2021   | The election ID to filter polling stations by. |

#### Response

- Returns a list of `PollingStations` matching the given zipcode and election ID.

---

### 2. Get Paginated List of Polling Stations

**GET** `/`

#### Query Parameters

| Parameter  | Type   | Required | Default  | Description                       |
|------------|--------|----------|----------|---------------------------------|
| electionId | String | No       | TK2021   | The election ID to filter polling stations by. |
| page       | int    | No       | 0        | Zero-based page index.           |
| size       | int    | No       | 15       | Number of items per page.        |

#### Response

- Returns a paginated list (`Page<PollingStations>`) of polling stations for the specified election.

---

### 3. Get Polling Station by ID

**GET** `/{id}`

#### Path Parameters

| Parameter | Type | Required | Description                    |
|-----------|------|----------|-------------------------------|
| id        | Long | Yes      | The unique ID of the polling station. |

#### Response

- Returns the `PollingStations` entity corresponding to the provided ID.

---

## Notes

- All endpoints rely on the `PollingStationsService` for business logic.
- Default election ID used is `"TK2021"` unless specified otherwise.
