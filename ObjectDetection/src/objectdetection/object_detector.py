import cv2
from cv2 import VideoCapture
from objectdetection.cap_detector import CAPDetector

from ultralytics import solutions


class ObjectDetector(CAPDetector):

    def __init__(self, capture: VideoCapture, model: str) -> None:
        self.model_name = model
        self.model = solutions.DistanceCalculation(model=self.model_name)

        super().__init__(capture)

    def _read_cap(self, frame: cv2.typing.MatLike) -> None:
        processing = self.model.process(frame)

        assert self.model.tracks is not None
        tracks = self.model.tracks.cpu().numpy()

        for t in tracks:
            pass

        cv2.imshow(f"{self.uuid}", frame)

    def get_json(self) -> str | None:
        pass
