import { apiFetch } from '@/services/api.ts'
import type { PollingStation } from '@/interface/PollingStation.ts'

/**
 * Service class to interact with polling stations API endpoints.
 * Provides methods to fetch polling stations data with pagination, search by zipcode,
 * and retrieve details of a single polling station by ID.
 */
export class PollingStationsService {

  /**
   * Fetch a paginated list of polling stations optionally filtered by election ID.
   *
   * @param {number} page - The page number to fetch (zero-based).
   * @param {number} size - The number of items per page.
   * @param {string} [electionId] - Optional election ID to filter polling stations.
   * @returns {Promise<PollingStation[] | null>} A promise resolving to an array of polling stations or null on failure.
   * @throws Will throw an error if the API request fails.
   */
  static async getPollingStations(page: number, size: number, electionId?: string): Promise<PollingStation[] | null> {
    try {
      let url = `/pollingstations?page=${page}&size=${size}`
      if (electionId) {
        url += `&electionId=${electionId}`
      }
      return await apiFetch<PollingStation[]>(url)
    } catch (error) {
      console.error(error)
      throw error
    }
  }

  /**
   * Search for polling stations by zipcode, optionally filtered by election ID.
   *
   * @param {string} zipcode - The zipcode to search polling stations for.
   * @param {string} [electionId] - Optional election ID to filter polling stations.
   * @returns {Promise<PollingStation[] | null>} A promise resolving to an array of polling stations or null on failure.
   * @throws Will throw an error if the API request fails.
   */
  static async searchPollingStationByZipcode(zipcode: string, electionId?: string): Promise<PollingStation[] | null> {
    try {
      let url = `/pollingstations/search?zipcode=${zipcode}`
      if (electionId) {
        url += `&electionId=${electionId}`
      }
      return await apiFetch<PollingStation[]>(url)
    } catch (error) {
      console.error(error)
      throw error
    }
  }

  /**
   * Retrieve detailed information about a polling station by its unique ID.
   *
   * @param {number} id - The unique identifier of the polling station.
   * @returns {Promise<PollingStation | null>} A promise resolving to the polling station object or null if not found.
   * @throws Will throw an error if the API request fails.
   */
  static async getPollingStationById(id:number): Promise<PollingStation | null> {
    try {
      return await apiFetch<PollingStation>(`/pollingstations/${id}`)
    } catch (error) {
      console.error(error)
      throw error
    }
  }

}
