from networktables import NetworkTablesInstance
import cv2

from objectdetection.april_detector import AprilDetector
from objectdetection.object_detector import ObjectDetector


def main() -> None:
    team_number = 7553
    client_name = "DetectionClient"

    # network table
    nt = NetworkTablesInstance.getDefault()
    nt.setServerTeam(team_number)
    nt.startClient(client_name)

    captures: list[cv2.VideoCapture] = [
        # cv2.VideoCapture("test.mp4"),
        cv2.VideoCapture("apriltagtest.mp4"),
    ]

    # april tag detection
    april_family = "tag36h11"
    april_size = 0.1651
    # object detection
    model_dataset = "yolov8n.pt"

    detectors = create_captures(captures, april_family, april_size, model_dataset)

    while True:
        for april_detector, object_detector in detectors:
            april_detector.update()
            object_detector.update()

        cv2.waitKey(60)


def create_captures(
    captures: list[cv2.VideoCapture],
    april_family: str,
    april_size: float,
    model_dataset: str,
) -> list[tuple[AprilDetector, ObjectDetector]]:
    detectors: list[tuple[AprilDetector, ObjectDetector]] = []
    for cap in captures:
        april_detector = AprilDetector(cap, april_family, april_size, (0, 0, 0, 0))
        object_detector = ObjectDetector(cap, model_dataset)
        detectors.append((april_detector, object_detector))
    return detectors
