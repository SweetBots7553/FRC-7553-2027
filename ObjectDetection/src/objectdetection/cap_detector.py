import cv2
from ultralytics import solutions
from abc import ABC, abstractmethod
import uuid


class CAPDetector(ABC):

    @abstractmethod
    def __init__(self, capture: cv2.VideoCapture) -> None:
        self.capture = capture
        self.uuid = str(uuid.uuid4())

    def update(self) -> None:
        ret, frame = self.capture.read()
        if not ret:
            return
        self._read_cap(frame)

    @abstractmethod
    def _read_cap(self, frame: cv2.typing.MatLike):
        pass

    @abstractmethod
    def get_json(self) -> str | None:
        pass
