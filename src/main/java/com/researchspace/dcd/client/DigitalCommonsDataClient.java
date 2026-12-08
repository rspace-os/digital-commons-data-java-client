package com.researchspace.dcd.client;

import com.researchspace.dcd.model.DigitalCommonDataSubmission;
import com.researchspace.dcd.model.DigitalCommonsDataDataset;
import com.researchspace.dcd.model.DigitalCommonsDataFile;
import com.researchspace.dcd.model.DigitalCommonsDataRelatedLink;
import java.io.File;
import java.io.IOException;

/**
 * API Client wrapper for making calls to Digital Commons Data API.
 */
public interface DigitalCommonsDataClient {

	/**
	 * Create a DigitalCommonsData Deposition.
	 *
	 * A DigitalCommonsData Dataset is used for  uploading records to DigitalCommonsData
	 * and acts as a conceptual grouping of files. Here, we provide one method
	 * for creating a new dataset
	 *
	 * @param submission The metadata to associate with the Deposition.
	 * @return The created DigitalCommonsDataDataset deposition.
	 */
	DigitalCommonsDataDataset createDataset(DigitalCommonDataSubmission submission) throws IOException;

	Boolean deleteDataset(String datasetId);

	Boolean testConnection();

	/**
	 * Once a DigitalCommonsData dataset has been created, files can be deposited within
	 * it.
	 *
	 * @param dataset The dataset into which the file will be deposited.
	 * @param filename The name of the file to be deposited.
	 * @param file The file to be deposited.
	 * @return The details of the successful deposit.
	 */
	DigitalCommonsDataFile depositFile(DigitalCommonsDataDataset dataset, String filename, File file) throws IOException;

	/**
	 * Adds a related link to a draft dataset.
	 *
	 * Digital Commons Data publishes no list of allowed relation types or source types.
	 * {@code related_to} and {@code dataset} are values seen on public datasets.
	 *
	 * @param datasetId The id of the draft dataset.
	 * @param href The address the link points to.
	 * @param relationType How the dataset relates to the linked resource, e.g. {@code related_to}.
	 * @param sourceType The kind of the linked resource, e.g. {@code dataset}.
	 * @return The created related link.
	 * @throws org.springframework.web.client.HttpClientErrorException if the service refuses the
	 *     request.
	 * @throws org.springframework.web.client.ResourceAccessException if the service cannot be
	 *     reached.
	 * @throws IllegalStateException if the service accepts the link but returns no body.
	 */
	DigitalCommonsDataRelatedLink addRelatedLink(
			String datasetId, String href, String relationType, String sourceType);

}
