import { apiFetch } from '@/services/api.ts'
import type { PartyVote } from '@/interface/PartyVote.ts'

/**
 * Service class to interact with polling station party votes API endpoints.
 * Provides methods to fetch party votes data for a specific election and polling station.
 */
export class PollingStationPartyVotesService {

  /**
   * Fetch party votes for a specific election and polling station.
   *
   * @param {string} electionId - The ID of the election.
   * @param {string} pollingStationId - The ID of the polling station.
   * @returns {Promise<PartyVote[] | null>} A promise resolving to an array of PartyVote objects or null on failure.
   * @throws Will throw an error if the API request fails.
   */
  static async getPartyVotes(electionId: string, pollingStationId: string): Promise<PartyVote[] | null> {
    try {
      const url = `/pollingstation-party-votes/${electionId}/${pollingStationId}`
      return await apiFetch<PartyVote[]>(url)
    } catch (error) {
      console.error(error)
      throw error
    }
  }
}
